package io.github.dougllasfps.imageliteapi.application.jwt;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

@Component
public class SecretKeyGenerator {

    private SecretKey key;

    public SecretKey getSecretKey() {
        if (key == null) {
            key = Jwts.SIG.HS256.key().build();
        }
        return key;
    }
}
