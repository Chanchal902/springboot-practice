package com.backend.springbootpractice.demo7;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public int saveProduct(Product product) {
        return productRepository.save(product);
    }

    public int updateProduct(int id, Product product) {
        return productRepository.update(id, product);
    }

    public int deleteProduct(int id) {
        return productRepository.deleteById(id);
    }

    public int patchProduct(int id, Map<String, Object> updates) {
        return productRepository.patchProduct(id, updates);
    }

    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    public Product findProductById(int id) {
        try {
            return productRepository.findById(id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Product> findProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
}
