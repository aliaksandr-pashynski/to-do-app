package com.pashynski.to_do_app.user.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserSaveDto {
    String email;
    String password;
    Boolean isEnabled;
    String role;
}