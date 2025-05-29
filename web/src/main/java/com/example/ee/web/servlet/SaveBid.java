package com.example.ee.web.servlet;

import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteBidService;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.websocket.Session;

import java.io.IOException;

@WebServlet("/placebid")
public class SaveBid extends HttpServlet {

    @EJB
    RemoteBidService remoteBidService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String bid = req.getParameter("bid");
        String productId = req.getParameter("PId");

        User user = (User) req.getSession().getAttribute("user");

        remoteBidService.placeBid(Integer.parseInt(productId),user.getId(),Double.parseDouble(bid));

//        System.out.println("bid: " + bid+" productId: " + productId+" user: " + user.getUsername());


        resp.getWriter().write("success");
    }
}
