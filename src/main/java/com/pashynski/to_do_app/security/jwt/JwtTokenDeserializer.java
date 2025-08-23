package com.pashynski.to_do_app.security.jwt;

import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

import java.math.BigInteger;
import java.util.function.Function;

public class JwtTokenDeserializer implements Function<String, JwtToken> {
    private final String secret;

    public JwtTokenDeserializer(String secret) {
        this.secret = secret;
    }

    @Override
    public JwtToken apply(String s) {
        try {
            SignedJWT signedJWT = SignedJWT.parse(s);
            JWSVerifier verifier = new MACVerifier(secret);
            boolean verified = signedJWT.verify(verifier);
            if (verified) {
                JWTClaimsSet claimsSet = signedJWT.getJWTClaimsSet();
                return new JwtToken(
                        claimsSet.getJWTID(),
                        BigInteger.valueOf(claimsSet.getLongClaim("userId")),
                        claimsSet.getSubject(),
                        claimsSet.getStringListClaim("authorities"),
                        claimsSet.getIssueTime().toInstant(),
                        claimsSet.getExpirationTime().toInstant()
                );
            }
        } catch (Exception e) {
            //todo add logs
        }
        return null;
    }
}