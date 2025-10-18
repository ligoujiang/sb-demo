package com.pxy.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

public class jwtUtil {

    // 使用JJWT自动生成的安全密钥
    //该方法只能配合threadlocal才能有效，而且重启服务器token就会失效
    //private static final SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();


    // 使用至少32字符的密钥（256位）
    private static final String SECRET_STRING = "my-super-secure-key-1234567890-abcdefghij";
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    //创建jwt令牌
    public static String createJWT(Map<String, Object> claims){
        return Jwts.builder()
                .claims(claims)  //自定义信息载荷
                .expiration(new Date(System.currentTimeMillis() + 86400000))  // 失效时间,24小时
                .signWith(SECRET_KEY)  // 自动推断算法，不需要指定 SignatureAlgorithm
                .compact();
    }

    //解密jwt令牌
    public static Claims parseJWT(String token){
        return Jwts.parser()
                .verifyWith(SECRET_KEY) //密钥
                .build()
                .parseSignedClaims(token) //jwt令牌
                .getPayload();
    }
}
