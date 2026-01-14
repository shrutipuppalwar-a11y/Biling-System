package org.example.biling.service;

import org.example.biling.exception.ResourceNotFound;
import org.example.biling.model.Product;
import org.example.biling.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product createProduct(Product product){
        try {
            repository.save(product);
        }catch (Exception e){
            System.out.println(e);
            throw e;
        }
        return product;
    }

    public Product findById(int id){
        try {
            return repository.findById(id);
        }catch (Exception e){
            throw e;
        }
    }

    public Product deleteById(int id){
        try {
            return repository.deleteById(id);

        }catch (Exception e){
            throw e;
        }
    }

    public Product updateProduct(int id, Product product){
        try {
            return repository.updateById(id, product);
        }catch (ResourceNotFound e){
            throw e;
        }
    }

    public List<Product> searchByName(String name){
        try{
            return repository.searchByName(name);
        }catch (Exception e){
            throw e;
        }
    }

    public List<Product> filterProduct(int min, int max){
        try {
            return repository.filterProduct(min, max);
        } catch (Exception e) {
            throw e;
        }
    }
}

