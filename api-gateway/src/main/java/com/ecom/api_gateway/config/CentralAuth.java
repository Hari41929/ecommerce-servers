package com.ecom.api_gateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;

import com.ecom.api_gateway.model.AuthResponse;

import reactor.core.publisher.Mono;

// @Component
public class CentralAuth implements GlobalFilter, Ordered {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Override
    public int getOrder() {
        return -1; // run early
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // Skip login & signup
        if (path.startsWith("/api/login") || path.startsWith("/api/signup")) {
            return chain.filter(exchange);
        }

        String authToken = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authToken == null || !authToken.startsWith("Bearer ")) {
            return this.onError(exchange, "Missing or invalid Authorization header", HttpStatus.UNAUTHORIZED);
        }

        System.out.println("came here");

        return webClientBuilder.build()
        .get()
        .uri("http://USERAUTHANDCREATION/authenticating/me")
        .header(HttpHeaders.AUTHORIZATION, authToken)
        .retrieve()
        .bodyToMono(AuthResponse.class)
        .flatMap(authResponse -> {
            if (!authResponse.isValid()) {
                return this.onError(exchange, "Invalid token", HttpStatus.UNAUTHORIZED);
            }

            if (path.startsWith("/product/create") &&
                !"creator".equalsIgnoreCase(authResponse.getRole())) {
                return this.onError(exchange, "Access denied for role: " + authResponse.getRole(),
                        HttpStatus.FORBIDDEN);
            }

            // Attach userId and role to request headers
            ServerWebExchange mutatedExchange = exchange.mutate()
                    .request(r -> r.headers(headers -> {
                        headers.add("X-User-Id", authResponse.getUserId());
                        headers.add("X-User-Role", authResponse.getRole());
                    }))
                    .build();

            return chain.filter(mutatedExchange);
        })
        .onErrorResume(e -> this.onError(exchange, "Auth service error: " + e.getMessage(),
                HttpStatus.UNAUTHORIZED));


    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus status) {
        exchange.getResponse().setStatusCode(status);
        return exchange.getResponse().setComplete();
    }
}
