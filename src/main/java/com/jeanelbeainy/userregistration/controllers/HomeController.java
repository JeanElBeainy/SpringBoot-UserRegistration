package com.jeanelbeainy.userregistration.controllers;

import com.jeanelbeainy.userregistration.Repositories.AppUserRepository;
import com.jeanelbeainy.userregistration.models.AppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
        model.addAttribute("RegisterDto", registerDto);

        return "edit";
    }
//
//    @PostMapping("/profile/edit")
//    public String editProfile(Model model, @RequestParam int id,
//                              @Valid @ModelAttribute RegisterDto userDto) {
//        try {
//            AppUser user = appUserRepository.findById(id);
//            user.setFirstName(userDto.getFirstName());
//            user.setLastName(userDto.getLastName());
//            user.setEmail(userDto.getEmail());
//            user.setPhone(userDto.getPhone());
//            user.setAddress(userDto.getAddress());
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//        return "redirect:/profile";
//    }
}
