package com.fade.E_commerce.contoller;

import com.fade.E_commerce.model.Product;
import com.fade.E_commerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.service.annotation.DeleteExchange;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;


    @GetMapping("/greet")
    public String greet(){
        return " hi ";
    }
    @GetMapping("/products")
    public ResponseEntity <List<Product>> getallproduct(){
        return new ResponseEntity<>(service.getallproduct(), HttpStatus.OK) ;
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product>getproduct(@PathVariable int id){
        Product product =service.getProductByID(id);
        if(product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product,
                                         @RequestPart MultipartFile imageFile ){
        try {
            Product product1 = service.addProduct(product,imageFile);
            return new ResponseEntity<>(product1,HttpStatus.CREATED);

        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

        }


    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int id){
        Product product =service.getProductByID(id);
        byte[] imageFile = product.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);

    }
    @PutMapping("/product/{id}")
    public ResponseEntity<String>updateProduct(@PathVariable int id,@RequestPart Product product,
                                               @RequestPart MultipartFile imageFile){
        Product product1 = null;
        try {
            product1 = service.updateProduct(id,product,imageFile);
        } catch (IOException e) {
            return  new ResponseEntity<>("FAILED TO UPDATE",HttpStatus.BAD_REQUEST);
        }
        if(product1 != null){
          return   new ResponseEntity<>("UPDATED",HttpStatus.OK);
        }
        else {
          return  new ResponseEntity<>("FAILED TO UPDATE",HttpStatus.BAD_REQUEST);
        }

    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String >deleteProduct(@PathVariable int id){
        Product product =service.getProductByID(id);
        if(product != null){
            service.deleteProduct(id);
            return new ResponseEntity<>("DELETED",HttpStatus.OK);

        }
        else {
            return  new ResponseEntity<>("PRODUCT NOT FOUND ",HttpStatus.NOT_FOUND);
        }

    }
    @GetMapping("products/search")
    public ResponseEntity<List<Product >> searchProduct( @RequestParam String keyword){
        System.out.println("searching with "+keyword);
        List<Product> products =service.searchProduct(keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);

    }
}
