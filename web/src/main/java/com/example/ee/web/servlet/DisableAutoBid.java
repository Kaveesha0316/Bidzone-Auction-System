package com.example.ee.web.servlet;

import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteDataStorage;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/disbleautobid")
public class DisableAutoBid extends HttpServlet {

    @EJB
    RemoteDataStorage remoteDataStorage;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String productId = req.getParameter("PId");
        User user = (User) req.getSession().getAttribute("user");

        remoteDataStorage.removeAutoBid(Integer.parseInt(productId), user.getId());
        System.out.println("Auto bid removed");
        resp.getWriter().write("success");
    }
}
