package com.pashynski.to_do_app.security.jwt;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;


@Getter
public class UserWithToken extends User {
    private final JwtToken token;

    public UserWithToken(
            String username,
            String password,
            Collection<? extends GrantedAuthority> authorities,
            JwtToken token
    ) {
        super(username, password, authorities);
        this.token = token;
    }
}