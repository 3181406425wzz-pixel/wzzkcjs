package com.smartshop.controller;

import com.smartshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/manage")
    public String manage(Model model) {
        model.addAttribute("users", userMapper.findAll());
        return "user/manage";
    }

    @GetMapping("/toggleActive")
    public String toggleActive(@RequestParam Integer id, @RequestParam Integer active) {
        userMapper.updateActive(id, active);
        return "redirect:/user/manage";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Integer id) {
        userMapper.deleteRoles(id);
        userMapper.deleteById(id);
        return "redirect:/user/manage";
    }
}
