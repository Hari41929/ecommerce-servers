package com.ecomm.user_product.FeignInterface;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ecomm.user_product.model.MyUser;

@FeignClient(name = "UserAuthAndCreation")
public interface AuthInterface {

    @PostMapping("/api/getId")
    int userId(@RequestBody String token);

    @PostMapping("/api/getuser")
    public MyUser getUser(@RequestBody String token);
}
