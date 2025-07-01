package com.pashynski.to_do_app.user.controller;

import com.pashynski.to_do_app.user.model.UserDto;
import com.pashynski.to_do_app.user.model.UserSaveDto;
import com.pashynski.to_do_app.user.request.UserLoginRequest;
import com.pashynski.to_do_app.user.request.UserRegisterRequest;
import com.pashynski.to_do_app.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private final AuthenticationManager authenticationManager;

    private final SecurityContextRepository securityContextRepository;

    @GetMapping("/register")
    public String registerUser(@ModelAttribute("userData") UserRegisterRequest userRegisterRequest) {
        return "register";
    }

    @PostMapping("/register")
    public String registerUserForm(
            @Valid @ModelAttribute("userData") UserRegisterRequest userData,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            return "register";
        }
        //todo redirect to login
        UserSaveDto userSaveDto = new UserSaveDto(userData.getEmail(), userData.getPassword(), true, "app_user");
        UserDto saved = userService.save(userSaveDto);
        redirectAttributes.addFlashAttribute("userData", saved);
        return "redirect:/details";
    }

    @GetMapping("/login")
    public String loginPage(@ModelAttribute UserLoginRequest loginRequest) {
        return "login";
    }


    @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }

    @PostMapping("/login")
    public String loginForm(
            @Valid @ModelAttribute UserLoginRequest loginRequest,
            BindingResult bindingResult,
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        if (bindingResult.hasErrors()) {
            return "login";
        }
        try {
            UsernamePasswordAuthenticationToken token = UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.getEmail(), loginRequest.getPassword());
            Authentication authentication = authenticationManager.authenticate(token);
            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            securityContextRepository.saveContext(context, request, response);
        } catch (AuthenticationException e) {
            bindingResult.rejectValue("password", "error.email", "Invalid email or password");
            return "login";
        }
        return "redirect:/details";
    }

    @GetMapping("/details")
    public String details(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("userData", userDetails.getUsername());
        return "details";
    }
}