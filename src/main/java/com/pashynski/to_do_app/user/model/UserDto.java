package com.pashynski.to_do_app.user.model;

import java.math.BigInteger;
import java.util.Date;

public record UserDto(
        BigInteger id,
        String email,
        Date createdAt,
        Boolean isEnabled,
        String role
) {
}