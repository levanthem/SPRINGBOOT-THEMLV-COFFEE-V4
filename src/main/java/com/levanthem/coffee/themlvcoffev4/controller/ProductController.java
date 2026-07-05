package com.levanthem.coffee.themlvcoffev4.controller;

import com.levanthem.coffee.themlvcoffev4.entity.Product;
import com.levanthem.coffee.themlvcoffev4.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;

@Controller
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products";
    }
    @GetMapping("products/edit/{id}")
    public String edit(@PathVariable("id") String id,Model model){
        model.addAttribute("oneProduct", productService.getProductById(id));
        return "product-form";
    }


    @GetMapping("products/create")
    public String create(Model model){
        model.addAttribute("oneProduct", new Product());   // tao moi truyền new contructỏ rỗng ko có gì là xong
        return "product-form";
    }

}
