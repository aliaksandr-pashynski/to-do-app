package com.pashynski.to_do_app.user.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class UserRegisterRequest {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(min = 5, max = 20, message = "Password length should be between 5 and 20 characters")
    private String password;
    
    @NotBlank
    @Size(min = 5, max = 20, message = "Password length should be between 5 and 20 characters")
    private String confirmPassword;

    @AssertTrue(message = "Passwords must match")
    public boolean isPasswordMatch() {
        if (password == null || confirmPassword == null) {
            return false;
        }
        return password.equals(confirmPassword);
    }
}