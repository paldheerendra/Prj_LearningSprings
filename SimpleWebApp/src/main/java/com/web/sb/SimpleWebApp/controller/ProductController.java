package com.web.sb.SimpleWebApp.controller;

import com.web.sb.SimpleWebApp.model.Product;
import com.web.sb.SimpleWebApp.service.ProductService;
import com.web.sb.SimpleWebApp.service.ProductService1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
        @Autowired
        ProductService1 productService;

       //@RequestMapping("/products", method = RequestMethod.GET) //this is equivalent to @GetMapping("/products")
        @GetMapping("/products")
        public List<Product> getProducts() {
            return productService.getProducts();
        }

        @GetMapping("/products/{id}")
        public Product getProductById(@PathVariable int id) {
            return productService.getProductById(id);
        }

        @PostMapping("/product")
        public void addProduct(@RequestBody Product product) { //@RequestBody annotation is used to bind the HTTP request body to a method parameter. In this case, it binds the JSON representation of a Product object sent in the request body to the product parameter of the addProduct method.
            System.out.println(product);
            productService.addProduct(product);
        }

        @PutMapping("/products/{id}")
        public void updateProduct(@PathVariable int id, @RequestBody Product product) {
            // Logic to update a product by ID
            System.out.println(product);
            productService.updateProduct(id, product);
        }

        @DeleteMapping("/products/{id}")
        public void deleteProduct(@PathVariable int id) {
            // Logic to delete a product by ID
            productService.deleteProduct(id);
        }
}
