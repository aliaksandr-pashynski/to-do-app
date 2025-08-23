package com.pashynski.to_do_app.user.service;

import com.pashynski.to_do_app.role.entity.RoleEntity;
import com.pashynski.to_do_app.role.repository.RoleRepository;
import com.pashynski.to_do_app.security.jwt.AppUser;
import com.pashynski.to_do_app.user.entity.UserEntity;
import com.pashynski.to_do_app.user.model.UserDto;
import com.pashynski.to_do_app.user.model.UserSaveDto;
import com.pashynski.to_do_app.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDto save(UserSaveDto saveDto) {
        RoleEntity roleEntity = roleRepository.findByName(saveDto.getRole()).orElseThrow();

        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(saveDto.getEmail());
        userEntity.setPassword(passwordEncoder.encode(saveDto.getPassword()));
        userEntity.setIsEnabled(saveDto.getIsEnabled());
        userEntity.setRole(roleEntity);

        UserEntity savedUser = userRepository.saveAndFlush(userEntity);

        return new UserDto(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getCreatedAt(),
                savedUser.getIsEnabled(),
                savedUser.getRole().getName()
        );
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findByEmail(username);
        if (userEntity == null) {
            throw new UsernameNotFoundException("User not found");
        }
        return new AppUser(
                userEntity.getEmail(),
                userEntity.getPassword(),
                AuthorityUtils.createAuthorityList(userEntity.getRole().getName()),
                userEntity.getId()
        );
    }
}