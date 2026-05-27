package com.fade.E_commerce.service;

import com.fade.E_commerce.model.Product;
import com.fade.E_commerce.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;


    public List<Product>getallproduct(){
       return repo.findAll();
    }
    public Product getProductByID(int id){
        return repo.findById(id).orElse(null);
    }
    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
       product.setImageType(imageFile.getContentType());
       product.setImageName(imageFile.getOriginalFilename());
       product.setImageData(imageFile.getBytes());
       return  repo.save(product);


    }


    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setId(id);
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageData(imageFile.getBytes());
        product.setImageType(imageFile.getContentType());
        return  repo.save(product);

    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return repo.searchProduct(keyword);
    }
}
