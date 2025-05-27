package com.example.ee.core.remote;

import com.example.ee.core.model.User;
import jakarta.ejb.Remote;

@Remote
public interface RemoteLogin {
    public boolean validate(String username, String password);
    public User findUser(String username);
}
