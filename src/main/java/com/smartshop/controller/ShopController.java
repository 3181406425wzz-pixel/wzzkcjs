package com.smartshop.controller;

import com.smartshop.entity.Category;
import com.smartshop.entity.Product;
import com.smartshop.service.CategoryService;
import com.smartshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ShopController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/shop")
    public String shop(@RequestParam(required = false) Integer catId,
                       @RequestParam(required = false) String keyword,
                       Model model) {
        List<Product> allProducts = productService.listAllWithCategory();
        List<Category> categories = categoryService.listAll();

        model.addAttribute("categories", categories);
        model.addAttribute("currentCatId", catId);
        model.addAttribute("keyword", keyword);

        if (keyword != null && !keyword.trim().isEmpty()) {
            String kw = keyword.trim().toLowerCase();
            allProducts = allProducts.stream()
                .filter(p -> matchesKeyword(p, kw))
                .collect(Collectors.toList());
            model.addAttribute("hotProducts", new ArrayList<Product>());
            model.addAttribute("newProducts", new ArrayList<Product>());
            model.addAttribute("discountProducts", new ArrayList<Product>());
            model.addAttribute("products", allProducts);
        } else if (catId != null && catId > 0) {
            model.addAttribute("hotProducts", new ArrayList<Product>());
            model.addAttribute("newProducts", new ArrayList<Product>());
            model.addAttribute("discountProducts", new ArrayList<Product>());
            model.addAttribute("products", filterByCatId(allProducts, catId));
        } else {
            model.addAttribute("hotProducts", filter(allProducts, "hot"));
            model.addAttribute("newProducts", filter(allProducts, "new"));
            model.addAttribute("discountProducts", filter(allProducts, "discount"));
            model.addAttribute("products", allProducts);
        }
        return "shop";
    }

    private boolean matchesKeyword(Product p, String kw) {
        if (p.getName() != null && p.getName().toLowerCase().contains(kw)) return true;
        if (p.getCode() != null && p.getCode().toLowerCase().contains(kw)) return true;
        if (p.getDescp() != null && p.getDescp().toLowerCase().contains(kw)) return true;
        if (p.getSpecs() != null && p.getSpecs().toLowerCase().contains(kw)) return true;
        if (p.getKeywords() != null && p.getKeywords().toLowerCase().contains(kw)) return true;
        if (p.getCatName() != null && p.getCatName().toLowerCase().contains(kw)) return true;
        return false;
    }

    private List<Product> filter(List<Product> list, String type) {
        switch (type) {
            case "hot":
                return list.stream().filter(p -> p.getIsHot() != null && p.getIsHot() == 1).collect(Collectors.toList());
            case "new":
                return list.stream().filter(p -> p.getIsNew() != null && p.getIsNew() == 1).collect(Collectors.toList());
            case "discount":
                return list.stream().filter(p -> p.getDiscount() != null && p.getDiscount() < 1.0).collect(Collectors.toList());
            default:
                return list;
        }
    }

    private List<Product> filterByCatId(List<Product> list, Integer catId) {
        return list.stream().filter(p -> p.getCatId() != null && p.getCatId().equals(catId)).collect(Collectors.toList());
    }
}
