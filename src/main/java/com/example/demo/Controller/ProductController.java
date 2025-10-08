package com.example.demo.Controller;

import com.example.demo.Model.product;

import com.example.demo.Service.prodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private prodService service;

    @RequestMapping("/")
    public String greet(){
        return "Hello World";
    }

    @GetMapping("/products")
    public ResponseEntity<List<product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<product> getProduct(@PathVariable int id) {
        product prod  = service.getProduct(id);
        if(prod != null){
            return new ResponseEntity<>(prod,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart product prod, @RequestPart MultipartFile imagefile){
        try {
            product prod1 = service.addProduct(prod, imagefile);
            return new ResponseEntity<>(prod1,HttpStatus.CREATED);
        }catch(Exception e){
                return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("product/{id}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int id){
        product prod = service.getProduct(id);
        byte[] imagefile = prod.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(prod.getImageType()))
                .body(imagefile);

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart product prod, @RequestPart MultipartFile imagefile){
        product prod2 = null;
        try {
            prod2 = service.updateProduct(id,prod,imagefile);
        } catch (IOException e) {
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
        }
        if(prod2 != null){
               return new ResponseEntity<>("Updated",HttpStatus.OK);
           }else{
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
           }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        product prod = service.getProduct(id);
        if(prod != null) {
             service.deleteProduct(id);
             return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Product not found",HttpStatus.BAD_REQUEST);
        }
    }

}
