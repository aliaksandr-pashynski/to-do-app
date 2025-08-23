package com.pashynski.to_do_app.security.jwt;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.math.BigInteger;
import java.util.Collection;

public class AppUser extends User {
    @Getter
    private final BigInteger userId;

    public AppUser(
            String username,
            String password,
            Collection<? extends GrantedAuthority> authorities,
            BigInteger userId
    ) {
        super(username, password, authorities);
        this.userId = userId;
    }
}