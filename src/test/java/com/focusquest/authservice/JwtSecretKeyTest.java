package com.focusquest.authservice;

import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Base64;

import static io.jsonwebtoken.SignatureAlgorithm.HS256;

public class JwtSecretKeyTest {

    public static void main(String[] args){
        Key key = Keys.secretKeyFor(HS256);
        byte[] keyBytes = key.getEncoded();

        String base64Key = Base64.getEncoder().encodeToString(keyBytes);
        System.out.println("Base64 key (store this in application.yml):");
        System.out.println(base64Key);
    }
}
