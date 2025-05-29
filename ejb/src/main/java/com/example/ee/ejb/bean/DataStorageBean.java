package com.example.ee.ejb.bean;

import com.example.ee.core.model.Product;
import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteDataStorage;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Singleton
@Startup
public class DataStorageBean implements RemoteDataStorage {

    private List<User> userList;
    private Map<Integer, Product> productMap = new ConcurrentHashMap<>();




    @PostConstruct
    public void init(){
        userList = new ArrayList<User>();

        userList.add(new User(1,"kamal","123"));
        userList.add(new User(2,"nimal","456"));

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1);
        Date tomorrow = calendar.getTime();

// Format the date to a standard ISO-like format
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDate = sdf.format(tomorrow);

        productMap.put(1,new Product(1, "apll", "https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-silver-front.jpg","tttttttttttt t t ttt t ttttttttd sdfgfdgfgdg  df  d", 400, formattedDate));
        productMap.put(2,new Product(2,"apaasdsdll","https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-deep-purple.jpg","dfgfdgg t t tttdfgg t fgdg sdfgfdgfgdg  df  d",4800,formattedDate));


    }

    @Override
    public List<User> getUsers() {
        return userList;
    }

    @Override
    public Product getProductById(int id) {
        return productMap.get(id);
    }

    @Override
    public List<Product> getProducts() {
        return new ArrayList<>(productMap.values());
    }

}
