package com.focusquest.authservice.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

@Configuration
public class JwtConfig {

    @Autowired
    private KeyProperties keyProperties;
    @Bean
    public PrivateKey privateKey() throws Exception {
        byte[] keyBytes = Files.readAllBytes(Paths.get(keyProperties.getPrivateKey()));
        String pem = new String(keyBytes)
                .replaceAll("-----\\w+ PRIVATE KEY-----", "")
                .replaceAll("\\s", "");
        byte[] decoded = Base64.getDecoder().decode(pem);
        return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(decoded));
    }

    public String loadPublicKey() throws Exception {
        byte[] keyBytes = Files.readAllBytes(Paths.get(keyProperties.getPublicKey()));
        return new String(keyBytes);
    }
}
