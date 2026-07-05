package com.levanthem.coffee.themlvcoffev4.repository;

import com.levanthem.coffee.themlvcoffev4.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface CategoryRepo extends JpaRepository<Category,Long> {
        List<Category> findByNameContainingIgnoreCase(String name);

}
