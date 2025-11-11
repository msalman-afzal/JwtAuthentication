package com.jwt.response_request_token;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString

public class JwtRequest {


     private  String username;
     private  String password;


}
