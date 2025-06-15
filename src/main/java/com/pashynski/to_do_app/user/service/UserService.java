package com.pashynski.to_do_app.user.service;

import com.pashynski.to_do_app.user.model.UserDto;
import com.pashynski.to_do_app.user.model.UserSaveDto;

public interface UserService {

    UserDto save(UserSaveDto saveDto);
}