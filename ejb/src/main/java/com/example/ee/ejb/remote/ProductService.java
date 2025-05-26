package com.example.ee.ejb.remote;

import com.example.ee.core.model.Product;
import jakarta.ejb.Remote;

@Remote
public interface ProductService {

    Product getProduct(int id);
}
