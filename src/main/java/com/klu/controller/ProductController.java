package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Products;
import com.klu.service.ProductService;

@RestController
@RequestMapping("/Product")
public class ProductController {

    @Autowired
    ProductService pr;

    // Save
    @PostMapping("/saveProduct")
    public void saveProduct(@RequestBody Products p) {
        pr.saveProduct(p);
    }

    // Delete
    @DeleteMapping("/deleteProduct/{id}")
    public String deleteProduct(@PathVariable Long id) {
        return pr.deleteProduct(id);
    }

    // ✅ Update
    @PutMapping("/updateProduct/{id}")
    public String updateProduct(@PathVariable Long id, @RequestBody Products p) {
        return pr.updateProduct(id, p);
    }
}
