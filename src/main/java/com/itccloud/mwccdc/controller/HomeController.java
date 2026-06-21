package com.itccloud.mwccdc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import java.time.LocalDateTime;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("name", "Ted Bulbuc");
        model.addAttribute("major", "Stem MBA");
        model.addAttribute("serverTime", LocalDateTime.now());

        return "index-form";
    
	}
	
}
