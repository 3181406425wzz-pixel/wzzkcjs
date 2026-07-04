package com.smartshop.controller;

import com.smartshop.entity.Product;
import com.smartshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CheckoutController {

    @Autowired
    private ProductService productService;

    @GetMapping("/checkout")
    public String checkout(@RequestParam Integer id, Model model) {
        Product product = productService.getById(id);
        model.addAttribute("product", product);
        return "checkout";
    }
}
