package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    productRepo repo;

//    List<product> productList = new ArrayList<>(Arrays.asList(new product(101,"iphone",50000),new product(102,"Camera Canon",4904904)));
    public List<product> getProduct(){
        return repo.findAll();
    }


    public product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new product());
    }
    public void addProduct(product prod){
        repo.save(prod);
    }


    public void updateProduct(product prod){
       repo.save(prod);

    }

    public void deleteProduct(int id){
       repo.deleteById(id);

    }
}
