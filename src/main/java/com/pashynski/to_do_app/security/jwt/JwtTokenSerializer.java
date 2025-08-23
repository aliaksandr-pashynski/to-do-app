package com.pashynski.to_do_app.security.jwt;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

import java.util.Date;
import java.util.function.Function;

public class JwtTokenSerializer implements Function<JwtToken, String> {
    private final String secret;

    public JwtTokenSerializer(String secret) {
        this.secret = secret;
    }

    @Override
    public String apply(JwtToken jwtToken) {
        try {
            JWSSigner signer = new MACSigner(secret);

            JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                    .jwtID(jwtToken.id())
                    .subject(jwtToken.subject())
                    .claim("authorities", jwtToken.authorities())
                    .claim("userId", jwtToken.userId())
                    .issueTime(Date.from(jwtToken.createdAt()))
                    .expirationTime(Date.from(jwtToken.expiresAt()))
                    .build();

            SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claimsSet);
            signedJWT.sign(signer);
            return signedJWT.serialize();
        } catch (Exception e) {
            return null;
        }
    }
}