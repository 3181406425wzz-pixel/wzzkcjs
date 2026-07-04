package com.smartshop.controller;

import com.smartshop.entity.User;
import com.smartshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user, Model model) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()
                || user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            model.addAttribute("error", "用户名和密码不能为空");
            return "register";
        }
        User existing = userMapper.findByUsername(user.getUsername().trim());
        if (existing != null) {
            model.addAttribute("error", "用户名已存在");
            return "register";
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
        userMapper.insertUserRole(user.getId());
        return "redirect:/login?registered=true";
    }
}
