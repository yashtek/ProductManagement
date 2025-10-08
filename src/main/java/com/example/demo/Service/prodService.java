package com.example.demo.Service;

import com.example.demo.Model.product;
import com.example.demo.productRepository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class prodService {

    @Autowired
    private ProductRepo repo;

    public List<product> getAllProducts(){
        return repo.findAll();
    }

    public product getProduct(int id){
        return repo.findById(id).orElse(null);
    }

    public product addProduct(product prod, MultipartFile imagefile) throws IOException {
        prod.setImageName(imagefile.getOriginalFilename());
        prod.setImageType(imagefile.getContentType());
        prod.setImageData(imagefile.getBytes());
        return repo.save(prod);
    }


    public product updateProduct(int id, product prod, MultipartFile imagefile) throws IOException {
        prod.setImageData(imagefile.getBytes());
        prod.setImageName(imagefile.getOriginalFilename());
        prod.setImageType(imagefile.getContentType());
       return  repo.save(prod);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
}
