package com.rhisav.simplewebapp.Service;

import com.rhisav.simplewebapp.Model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Permission;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    List<Product> products =  new ArrayList<>(Arrays.asList(new Product(1, "iPhone", 999),
            new Product(2, "MacBook", 1999), new Product(3, "Camera", 1599)));


    public List<Product> getProducts() {
        return products;
    }

    public Product getProduct(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return new Product(0, "PRODUCT NOT FOUND!!!", 0);
    }


    public void addProduct(Product product) {
        products.add(product);
    }

    public void updateProduct(Product product) {
        for(Product p : products){
            if(p.getId() == product.getId()){
                p.setPrice(product.getPrice());
                p.setName(product.getName());
            }
        }
    }

    public void deleteProduct(int id) {
        products.remove(getProduct(id));
    }
}
