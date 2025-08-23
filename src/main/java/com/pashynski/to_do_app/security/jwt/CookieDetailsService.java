package com.pashynski.to_do_app.security.jwt;

import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.AuthenticationUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class CookieDetailsService implements AuthenticationUserDetailsService<PreAuthenticatedAuthenticationToken> {
    @Override
    public UserDetails loadUserDetails(PreAuthenticatedAuthenticationToken token) throws UsernameNotFoundException {
        JwtToken jwtToken = (JwtToken) token.getPrincipal();
        return new UserWithToken(
                jwtToken.subject(),
                token.getCredentials().toString(),
                AuthorityUtils.createAuthorityList(jwtToken.authorities()),
                ((JwtToken) token.getPrincipal()).userId(),
                jwtToken
        );
    }
}