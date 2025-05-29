package com.example.ee.ejb.bean;

import com.example.ee.core.model.Product;
import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteDataStorage;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Singleton
@Startup
public class DataStorageBean implements RemoteDataStorage {

    private List<User> userList;
    private List<Product> productList;



    @PostConstruct
    public void init(){
        userList = new ArrayList<User>();
        productList = new ArrayList<Product>();
        userList.add(new User(1,"kamal","123"));
        userList.add(new User(2,"nimal","456"));

        productList.add(new Product(1,"apll","https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-silver-front.jpg",400,new Date()));
        productList.add(new Product(2,"apaasdsdll","https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-deep-purple.jpg",4800,new Date()));


    }

    @Override
    public List<User> getUsers() {
        return userList;
    }

    @Override
    public List<Product> getProducts() {
        return productList;
    }

    @Override
    public Product getProductById(int id) {
       return productList.stream().filter(product -> product.getId() == id).findFirst().orElse(null);
    }

}
