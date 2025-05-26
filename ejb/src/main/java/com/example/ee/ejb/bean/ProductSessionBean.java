package com.example.ee.ejb.bean;

import com.example.ee.core.model.Product;
import com.example.ee.ejb.remote.ProductService;
import jakarta.ejb.Stateless;

@Stateless
public class ProductSessionBean implements ProductService {
    @Override
    public Product getProduct(int id) {
        return null;
    }
}
