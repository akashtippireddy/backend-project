package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Products;
import com.klu.repo.Productrepo;

@Service
public class ProductService {

    @Autowired
    Productrepo pr;

    // Save
    public void saveProduct(Products p) {
        pr.save(p);
    }

    // Delete
    public String deleteProduct(Long id) {
        pr.deleteById(id);
        return "delete success";
    }

    // Update
    public String updateProduct(Long id, Products updatedProduct) {
        Products existingProduct = pr.findById(id).orElse(null);

        if (existingProduct != null) {
            // Update fields (change based on your model fields)
            existingProduct.setProductname(updatedProduct.getProductname());
            existingProduct.setPrice(updatedProduct.getPrice());
            existingProduct.setQuantity(updatedProduct.getQuantity());

            pr.save(existingProduct);
            return "update success";
        } else {
            return "product not found";
        }
    }
}
