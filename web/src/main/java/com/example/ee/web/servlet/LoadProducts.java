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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/products")
public class LoadProducts extends HttpServlet {

    @EJB
    RemoteDataStorage remoteDataStorage;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Product> productList = remoteDataStorage.getProducts();

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // Fix: Wrap the list inside a map
        Map<String, Object> result = new HashMap<>();
        result.put("productList", productList);

        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
                .create();

        String json = gson.toJson(result);  // Not gson.toJson(products)
        resp.getWriter().write(json);
    }
}
