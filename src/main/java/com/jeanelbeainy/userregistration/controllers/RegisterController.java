package com.jeanelbeainy.userregistration.controllers;

import com.jeanelbeainy.userregistration.Repositories.AppUserRepository;
import com.jeanelbeainy.userregistration.config.Roles;
import com.jeanelbeainy.userregistration.models.AppUser;
import com.jeanelbeainy.userregistration.models.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Date;

@Controller
@RequestMapping("/register")
public class RegisterController {
    @Autowired
    private AppUserRepository appUserRepository;

    @GetMapping
    public String register(Model model) {
        RegisterDto registerDto = new RegisterDto();
        model.addAttribute(registerDto);
        model.addAttribute("success", false);
        return "register";
    }

    @PostMapping
    public String register(Model model, @Valid @ModelAttribute RegisterDto registerDto, BindingResult bindingResult) {
        if(!registerDto.getPassword().equals(registerDto.getConfirmPassword())) {
            bindingResult.addError(new FieldError(
                    "registerDto", "confirmPassword", "Passwords do not match"
            ));
        }

        AppUser appUser = appUserRepository.findByEmail(registerDto.getEmail());
        if(appUser != null) {
            bindingResult.addError(new FieldError(
                    "registerDto", "email", "Email already exists"
            ));
        }

        if(bindingResult.hasErrors()) {
            return "register";
        }

        try {
            var bCryptPasswordEncoder = new BCryptPasswordEncoder();
            appUser = new AppUser();
            appUser.setFirstName(registerDto.getFirstName());
            appUser.setLastName(registerDto.getLastName());
            appUser.setEmail(registerDto.getEmail());
            appUser.setPhone(registerDto.getPhone());
            appUser.setAddress(registerDto.getAddress());
            appUser.setPassword(bCryptPasswordEncoder.encode(registerDto.getPassword()));
            appUser.setRole(Roles.USER.name());
            appUser.setCreatedAt(new Date());
            appUserRepository.save(appUser);

            model.addAttribute("registerDto", new RegisterDto());
            model.addAttribute("success", true);

        } catch (Exception e) {
            bindingResult.addError(
                    new FieldError("registerDto", "firstName", e.getMessage())
            );
        }

        return "register";
    }
}
