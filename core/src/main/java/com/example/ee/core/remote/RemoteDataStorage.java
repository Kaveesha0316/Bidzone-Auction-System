package com.example.ee.core.remote;

import com.example.ee.core.model.AutoBidConfiger;
import com.example.ee.core.model.Product;
import com.example.ee.core.model.User;
import jakarta.ejb.Remote;

import java.util.List;

@Remote
public interface RemoteDataStorage {
    public List<User> getUsers();
    public List<Product> getProducts();
    public Product getProductById(int id);
    public void replaceProducts(Product oldProduct);
    public void registerAutoBidConfiger(AutoBidConfiger config);
    public List<AutoBidConfiger> getAutoBiddersConfigerForProduct(int productId);
    public User getUserById(int id);
    public void removeAutoBid(Integer pid, Integer uid);
}
