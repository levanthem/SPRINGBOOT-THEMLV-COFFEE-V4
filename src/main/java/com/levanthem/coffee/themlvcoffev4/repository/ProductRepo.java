package com.levanthem.coffee.themlvcoffev4.repository;

import com.levanthem.coffee.themlvcoffev4.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

@Component
public interface ProductRepo extends JpaRepository<Product,String> {
    //không cn viet ham CRUD


}
