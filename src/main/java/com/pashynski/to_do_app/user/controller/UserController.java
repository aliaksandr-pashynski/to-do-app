package com.pashynski.to_do_app.user.controller;

import com.pashynski.to_do_app.user.model.UserDto;
import com.pashynski.to_do_app.user.model.UserSaveDto;
import com.pashynski.to_do_app.user.request.UserRegisterRequest;
import com.pashynski.to_do_app.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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
        UserSaveDto userSaveDto = new UserSaveDto(userData.getEmail(), userData.getPassword(), true, "app_user");
        UserDto saved = userService.save(userSaveDto);
        redirectAttributes.addFlashAttribute("userData", saved);
        return "redirect:/details";
    }

    @GetMapping("/login")
    public String details(@ModelAttribute("userData") UserSaveDto userData) {
        return "login";
    }

    @GetMapping("/details")
    public String details(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("userData", userDetails.getUsername());
        return "details";
    }
}