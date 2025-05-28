package com.example.ee.web.servlet;

import com.example.ee.core.model.Product;
import com.example.ee.core.remote.RemoteDataStorage;
import com.google.gson.Gson;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/GetProduct")
public class GetProductServlet extends HttpServlet {

    @EJB
    RemoteDataStorage remoteDataStorage;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

       int productId = Integer.parseInt(req.getParameter("id"));
        Product product = remoteDataStorage.getProductById(productId);

        if (product == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Product not found");
            return;
        }
        resp.setContentType("application/json");
        new Gson().toJson(product, resp.getWriter());
        System.out.println(product.getName()+" "+productId);
    }
}
