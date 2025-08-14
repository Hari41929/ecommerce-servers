package com.ecom.UserAuthAndCreation.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
// @Builder
@AllArgsConstructor
public class AuthResponse {
     boolean valid;
     String userId;
     String role;


}

