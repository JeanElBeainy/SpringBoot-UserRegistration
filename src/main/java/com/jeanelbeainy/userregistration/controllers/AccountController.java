package com.jeanelbeainy.userregistration.controllers;

import com.jeanelbeainy.userregistration.Repositories.AppUserRepository;
import com.jeanelbeainy.userregistration.models.AppUser;
import com.jeanelbeainy.userregistration.models.UpdateUserRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/profile")
public class AccountController {

    @Autowired
    private AppUserRepository appUserRepository;

    @GetMapping
    public String profile() {
        return "profile";
    }

    @GetMapping("/edit")
    public String editProfile(Model model, Principal principal) {
        AppUser registerDto = appUserRepository.findByEmail(principal.getName());
        UpdateUserRequest updateUserRequest = new UpdateUserRequest(principal.getName());
        updateUserRequest.setFirstName(registerDto.getFirstName());
        updateUserRequest.setLastName(registerDto.getLastName());
        updateUserRequest.setPhone(registerDto.getPhone());
        updateUserRequest.setAddress(registerDto.getAddress());

        model.addAttribute("registerDto", updateUserRequest);
        return "edit";
    }

    @PostMapping("/edit")
    public String editProfile(Model model,
                              Principal principal,
                              @Valid @ModelAttribute UpdateUserRequest updateUserRequest,
                              BindingResult bindingResult) {

        try {
            AppUser user = appUserRepository.findByEmail(principal.getName());
            model.addAttribute("user", user);

            if(bindingResult.hasErrors())
                return "edit";

            System.out.println("Post request profile edit");
            System.out.println(user);
            System.out.println(updateUserRequest);

            user.setFirstName(updateUserRequest.getFirstName());
            user.setLastName(updateUserRequest.getLastName());
            user.setPhone(updateUserRequest.getPhone());
            user.setAddress(updateUserRequest.getAddress());

            System.out.println(user);
            System.out.println(updateUserRequest);

            appUserRepository.save(user);

        } catch (Exception e) {
            System.out.println("Exception during post profile edit: " + e.getMessage());
        }
        return "profile";
    }
}
