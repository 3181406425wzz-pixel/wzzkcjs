package com.smartshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InfoController {

    @GetMapping("/info")
    public String info(@RequestParam(defaultValue = "about") String section, Model model) {
        model.addAttribute("section", section);
        return "info";
    }
}