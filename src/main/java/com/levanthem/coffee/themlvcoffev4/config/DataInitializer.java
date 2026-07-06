package com.levanthem.coffee.themlvcoffev4.config;

import com.levanthem.coffee.themlvcoffev4.entity.Category;
import com.levanthem.coffee.themlvcoffev4.entity.Product;
import com.levanthem.coffee.themlvcoffev4.repository.CategoryRepo;
import com.levanthem.coffee.themlvcoffev4.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
// Tu chay 1 lan duy nhat dung tao table tao san data trong table

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private CategoryService categoryService;


    @Override
    public void run(String... args) throws Exception {
        // tao object nho service day xun
        //tao table 1 truoc, n sau
        Category cat1 = new Category("Tra Sữa", "Tra Sữa Trân châu");
        Category cat2 = new Category("Cà Phê", "Cà Phê Trung Nguyên Capuchino");
        Category cat3 = new Category("Bánh kẹo", "Bánh đủ thứ");
        Category cat4 = new Category("Nước ngọt", "Mỉinda Sodakem");


        Product p1c1 = new Product("TS01", "Tà tưa 01", 100, 10_000.0);
        Product p2c1 = new Product("TS02", "Tà tưa 02", 200, 20_000.0);
        Product p1c2 = new Product("CF01", "Cà phê 01", 110, 11_000.0);
        Product p2c2 = new Product("CF02", "Cà Phê 02", 210, 21_000.0);

        cat1.addProduct(p1c1);
        p1c1.setCategory(cat1);
        cat1.addProduct(p2c1);
        p2c1.setCategory(cat1);


        cat2.addProduct(p1c2);
        p1c2.setCategory(cat2);
        cat2.addProduct(p2c2);
        p2c2.setCategory(cat2);






        categoryService.saveCategory(cat1);
        categoryService.saveCategory(cat2);
        categoryService.saveCategory(cat3);
        categoryService.saveCategory(cat4);



    }
}
