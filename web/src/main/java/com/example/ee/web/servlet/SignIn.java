package com.example.ee.web.servlet;


//import com.example.ee.ejb.bean.LoginSessionBean;
import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteLogin;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/signin")
public class SignIn extends HttpServlet {

    @EJB
    RemoteLogin loginBean;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        resp.setContentType("text/plain"); // Set response type

        if (loginBean.validate(username, password)) {
            User user = loginBean.findUser(username);

            // Store user in session
            req.getSession().setAttribute("user", user);

            // Send success response
            resp.getWriter().write("success");
        } else {
            // Send failure response
            resp.getWriter().write("invalid");
        }
    }

}
