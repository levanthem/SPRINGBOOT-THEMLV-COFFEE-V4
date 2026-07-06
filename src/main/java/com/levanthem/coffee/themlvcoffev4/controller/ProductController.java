package com.levanthem.coffee.themlvcoffev4.controller;

import com.levanthem.coffee.themlvcoffev4.entity.Category;
import com.levanthem.coffee.themlvcoffev4.entity.Product;
import com.levanthem.coffee.themlvcoffev4.service.CategoryService;
import com.levanthem.coffee.themlvcoffev4.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;

import java.util.ArrayList;

@Controller
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", productService.getAllProducts());

        return "products";
    }
    @GetMapping("products/edit/{id}")
    public String edit(@PathVariable("id") String id,Model model){
        model.addAttribute("oneProduct", productService.getProductById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product-form";
    }


    @GetMapping("products/create")
    public String create(Model model){
        model.addAttribute("oneProduct", new Product());   // tao moi truyền new contructỏ rỗng ko có gì là xong
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product-form";
    }

//    @PostMapping("/products/save")
//    public String save(@RequestAttribute() Model model){
//        return
//    }

}
