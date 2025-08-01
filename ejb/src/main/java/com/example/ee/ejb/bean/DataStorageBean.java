package com.example.ee.ejb.bean;

import com.example.ee.core.model.AutoBidConfiger;
import com.example.ee.core.model.BidPlacedEvent;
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
    private ConcurrentHashMap<Integer, List<AutoBidConfiger>> autoBidConfigerMap ;


    @PostConstruct
    public void init(){
        userList = new ArrayList<User>();
        autoBidConfigerMap = new ConcurrentHashMap<>();

        userList.add(new User(1,"kamal","Ka123##"));
        userList.add(new User(2,"nimal","4FF56$7"));
        userList.add(new User(3,"sumal","7$$89Ws"));

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

// Product 1 – 30 minutes from now
        Calendar cal1 = Calendar.getInstance();
        cal1.add(Calendar.MINUTE, 30);
        String date1 = sdf.format(cal1.getTime());

// Product 2 – 35 minutes from now
        Calendar cal2 = Calendar.getInstance();
        cal2.add(Calendar.MINUTE, 35);
        String date2 = sdf.format(cal2.getTime());

// Product 3 – 40 minutes from now
        Calendar cal3 = Calendar.getInstance();
        cal3.add(Calendar.MINUTE, 40);
        String date3 = sdf.format(cal3.getTime());

// Product 4 – 45 minutes from now
        Calendar cal4 = Calendar.getInstance();
        cal4.add(Calendar.MINUTE, 45);
        String date4 = sdf.format(cal4.getTime());

// Product 5 – 50 minutes from now
        Calendar cal5 = Calendar.getInstance();
        cal5.add(Calendar.MINUTE, 50);
        String date5 = sdf.format(cal5.getTime());

// Add products with individual end times
        productMap.put(1, new Product(1, "Apple I Phone 13 Pro Max", "https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-silver-front.jpg", "Keep all your selections by saving this device...", 150000, date1, new ArrayList<>()));
        productMap.put(2, new Product(2, "Apple I Phone 14 Pro Max", "https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-deep-purple.jpg", "We encourage you to use any compatible USB‑C...", 260000, date2, new ArrayList<>()));
        productMap.put(3, new Product(3, "Apple I Phone 15 Pro Max", "https://tv-it.com/storage/manar-gamal/1-12-2023/iphone14-pro-max/iphone14-pro-max-14.webp", "As part of our efforts to reach carbon neutrality...", 270000, date3, new ArrayList<>()));
        productMap.put(4, new Product(4, "Apple I Phone 16 Pro Max", "https://www.mistermobile.com.sg/wp-content/uploads/2024/09/Apple-iPhone-16-Pro-Desert-Titanium-1.png", "Apple TV+ offer available to new and qualified...", 280000, date4, new ArrayList<>()));
        productMap.put(5, new Product(5, "Apple I Phone 12 Pro Max", "https://cdn.cdon.com/media-dynamic/images/product/cloud/store/CellPhones/000/132/186/182/132186182-275587693-11453-org.jpg", "This offer is not available if you or your Family...", 290000, date5, new ArrayList<>()));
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

    @Override
    public void replaceProducts(Product newProduct) {
        productMap.replace(newProduct.getId(), newProduct);
    }

    @Override
    public void registerAutoBidConfiger(AutoBidConfiger config) {
        autoBidConfigerMap.computeIfAbsent(config.getProductId(), k -> new ArrayList<>()).add(config);
    }

    @Override
    public List<AutoBidConfiger> getAutoBiddersConfigerForProduct(int productId) {
        return autoBidConfigerMap.getOrDefault(productId, new ArrayList<>());
    }

    @Override
    public User getUserById(int id) {
        for (User user : userList) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    @Override
    public void removeAutoBid(Integer pid, Integer uid) {
        List<AutoBidConfiger> configs = autoBidConfigerMap.get(pid);

        if (configs != null) {
            synchronized (configs) {
                configs.removeIf(config -> config.getUserId().equals(uid));
            }
        }
    }

}
