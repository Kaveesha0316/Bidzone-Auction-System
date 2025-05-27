package com.example.ee.web.servlet;

import com.example.ee.core.model.Product;
import com.example.ee.core.remote.RemoteDataStorage;
import com.google.gson.*;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/products")
public class LoadProducts extends HttpServlet {

    @EJB
    RemoteDataStorage remoteDataStorage;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Product> productList = remoteDataStorage.getProducts();

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        Gson gson = new Gson();

        String json = gson.toJson(productList);
        System.out.println(json);
        resp.getWriter().write(json);
    }
}
