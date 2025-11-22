package com.rhisav.simplewebapp.Controller;

import com.rhisav.simplewebapp.Model.Product;
import com.rhisav.simplewebapp.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    ProductService service;
    public ProductController(ProductService service) {
        this.service = service;
    }

    @RequestMapping("/products")
    public List<Product> getProudcts(){
        return service.getProducts();
    }

    @RequestMapping("/products/{id}")
    public Product getProduct(@PathVariable int id){
        return service.getProduct(id);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product product){
         service.addProduct(product);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product){
        service.updateProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id){
        service.deleteProduct(id);
    }
}
