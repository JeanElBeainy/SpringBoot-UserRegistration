package com.jeanelbeainy.userregistration.controllers;

import com.jeanelbeainy.userregistration.Repositories.AppUserRepository;
import com.jeanelbeainy.userregistration.models.AppUser;
import com.jeanelbeainy.userregistration.models.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@Controller
@RequestMapping("/")
public class HomeController {

    @Autowired
    private AppUserRepository appUserRepository;

    @GetMapping({"", "/"})
    public String home() {
        return "index";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }

    @GetMapping("/profile/edit")
    public String editProfile(Model model, Principal principal) {
        AppUser registerDto = appUserRepository.findByEmail(principal.getName());
        model.addAttribute("registerDto", registerDto);
        return "edit";
    }

    @PostMapping("/profile/edit")
    public String editProfile(Model model,
                              Principal principal,
                              @Valid @ModelAttribute RegisterDto registerDto,
                              BindingResult bindingResult) {

        try {
            AppUser user = appUserRepository.findByEmail(principal.getName());
            model.addAttribute("user", user);

            if(bindingResult.hasErrors())
                return "edit";

            System.out.println("Post request profile edit");

            user.setFirstName(registerDto.getFirstName());
            user.setLastName(registerDto.getLastName());
            user.setPhone(registerDto.getPhone());
            user.setAddress(registerDto.getAddress());

            appUserRepository.save(user);

        } catch (Exception e) {
            System.out.println("Exception during post profile edit: " + e.getMessage());
        }
        return "profile";
    }
}
