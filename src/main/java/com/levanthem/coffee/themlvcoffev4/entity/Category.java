package com.levanthem.coffee.themlvcoffev4.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Category")
public class Category {
    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.AUTO)   // ự tăng
    private Long id;  // tự tăng phải Long, = 2^18 value
    @Column(name = "Name", columnDefinition ="NVARCHAR(50)", length = 50,  nullable = false)
    private String name;
    @Column(name = "Description",columnDefinition = "NVARCHAR(100)", length = 100, nullable = false)
    private String description;

    // mapping 1 nhieu
    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL,  fetch = FetchType.LAZY)

    List<Product> products = new ArrayList<>();
    public void addProduct(Product product){
        products.add(product);
        product.setCategory(this);
    }
    public  void removeProduct(Product product){
        products.remove(product);
        product.setCategory(null);
    }
    public Category() {
    }

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
