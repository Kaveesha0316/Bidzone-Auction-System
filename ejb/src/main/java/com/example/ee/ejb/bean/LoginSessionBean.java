package com.example.ee.ejb.bean;

import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteDataStorage;
import com.example.ee.core.remote.RemoteLogin;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import java.util.List;

@Stateless
public class LoginSessionBean implements RemoteLogin {

    @EJB
    RemoteDataStorage dataStorageBean;


    @Override
    public boolean validate(String username, String password) {
        List<User> UserList = dataStorageBean.getUsers();

        return UserList.stream()
                .anyMatch(u -> u.getUsername().equals(username) && u.getPassword().equals(password));
    }

    @Override
    public User findUser(String username) {
        List<User> UserList = dataStorageBean.getUsers();

        return UserList.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }
}
