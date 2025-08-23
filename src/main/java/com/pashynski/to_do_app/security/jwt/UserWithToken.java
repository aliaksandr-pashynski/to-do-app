package com.pashynski.to_do_app.security.jwt;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;

import java.math.BigInteger;
import java.util.Collection;


@Getter
public class UserWithToken extends AppUser {
    private final JwtToken token;

    public UserWithToken(
            String username,
            String password,
            Collection<? extends GrantedAuthority> authorities,
            BigInteger userId,
            JwtToken token
    ) {
        super(username, password, authorities, userId);
        this.token = token;
    }
}