package com.levanthem.coffee.themlvcoffev4.service;

import com.levanthem.coffee.themlvcoffev4.entity.Category;
import com.levanthem.coffee.themlvcoffev4.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
//    @Autowired
//    private AccountService accountService;
    @Autowired
    private CategoryRepo categoryRepo;


    public CategoryService (CategoryRepo categoryRepo) {
        this.categoryRepo =  categoryRepo;
    }

    public void saveCategory(Category category) {
        categoryRepo.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepo.findAll();

    }

    

}
