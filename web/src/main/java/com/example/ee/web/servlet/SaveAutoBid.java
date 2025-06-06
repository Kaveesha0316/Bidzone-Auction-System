package com.example.ee.web.servlet;

import com.example.ee.core.model.AutoBidConfiger;
import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteBidService;
import com.example.ee.core.remote.RemoteDataStorage;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;

@WebServlet("/placeautobid")
public class SaveAutoBid extends HttpServlet {

    @EJB
    RemoteDataStorage remoteDataStorage;
    @EJB
    RemoteBidService remoteBidService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String bid = req.getParameter("bid");
        String currentBid = req.getParameter("currentBid");
        String productId = req.getParameter("PId");
        User user = (User) req.getSession().getAttribute("user");

        AutoBidConfiger autoBidConfiger = new AutoBidConfiger();
        autoBidConfiger.setUserId(user.getId());
        autoBidConfiger.setProductId(Integer.valueOf(productId));
        autoBidConfiger.setMaxBid(Double.parseDouble(bid));
        autoBidConfiger.setRegisteredAt(new Date());

        int a = Integer.parseInt(currentBid);
        String c = String.valueOf(a+20);

//        remoteBidService.placeBid(Integer.parseInt(productId),user.getId(),Double.parseDouble(c));

        remoteDataStorage.registerAutoBidConfiger(autoBidConfiger);
        resp.getWriter().write("success");
    }
}
