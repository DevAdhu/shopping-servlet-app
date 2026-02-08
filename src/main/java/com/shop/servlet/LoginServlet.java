package com.shop.servlet;

import com.shop.dao.UserDao;
import com.shop.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDao dao = new UserDao();
        User user = dao.login(username, password);

        if (user != null) {
            req.getSession().setAttribute("user", user);
            resp.sendRedirect("products");
        } else {
            resp.sendRedirect("login.jsp?error=1");
        }
    }
}
