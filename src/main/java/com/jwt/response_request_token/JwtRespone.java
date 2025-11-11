package com.jwt.response_request_token;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class JwtRespone {

       private  String jwttoken;
       private String username;
}
