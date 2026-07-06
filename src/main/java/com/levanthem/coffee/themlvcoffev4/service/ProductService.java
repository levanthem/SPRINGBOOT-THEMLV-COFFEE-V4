    package com.levanthem.coffee.themlvcoffev4.service;

    import com.levanthem.coffee.themlvcoffev4.entity.Product;
    import com.levanthem.coffee.themlvcoffev4.repository.ProductRepo;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Service;

    import java.util.List;

    @Service
    public class ProductService {
        @Autowired
        private ProductRepo productRepo;

        public List<Product> getAllProducts() {
            return productRepo.findAll();  // shơ san pham len web
        }
        public Product getProductById(String id){
            return productRepo.findById(id).get();
        }

        public void saveProduct(Product product) {
            productRepo.save(product);
        }

        public void deleteProduct(Product product) {
            productRepo.delete(product);
        }


    }
