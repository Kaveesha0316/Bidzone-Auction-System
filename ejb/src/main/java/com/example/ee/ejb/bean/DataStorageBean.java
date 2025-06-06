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

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MINUTE, 30);
        Date tomorrow = calendar.getTime();

// Format the date to a standard ISO-like format
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDate = sdf.format(tomorrow);

        productMap.put(1,new Product(1, "Apple I Phone 13 Pro Max", "https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-silver-front.jpg","Brand new condition t t ttt t ttttttttd sdfgfdgfgdg  df  d", 400, formattedDate, new ArrayList<BidPlacedEvent>()));
        productMap.put(2,new Product(2, "Apple I Phone 14 Pro Max", "https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-deep-purple.jpg", "Brand new condition . Imported   gfdgfgdg  df  d", 4800, formattedDate, new ArrayList<BidPlacedEvent>()));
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
