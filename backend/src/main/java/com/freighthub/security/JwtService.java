package com.freighthub.security;

import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET =
            Base64.getEncoder()
                    .encodeToString(
                            "FreightHubSecretKeyForJWTAuthentication2026"
                                    .getBytes());

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                Base64.getDecoder().decode(SECRET)
        );
    }

    public String generateToken(String email){

    return Jwts.builder()

            .subject(email)

            .issuedAt(new Date())

            .expiration(new Date(
                    System.currentTimeMillis()+86400000))

            .signWith(getSigningKey())

            .compact();

}
public String extractEmail(String token){

    return Jwts.parser()

            .verifyWith(getSigningKey())

            .build()

            .parseSignedClaims(token)

            .getPayload()

            .getSubject();

}
public boolean isTokenExpired(String token){

    Date expiry =

            Jwts.parser()

                    .verifyWith(getSigningKey())

                    .build()

                    .parseSignedClaims(token)

                    .getPayload()

                    .getExpiration();

    return expiry.before(new Date());

}
public boolean validateToken(
        String token,
        String email){

    return extractEmail(token)
            .equals(email)

            &&

            !isTokenExpired(token);

}
}