package com.shop.servlet;

import com.shop.dao.UserDao;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDao dao = new UserDao();
        boolean success = dao.register(username, password);
        
        if (success) {
            resp.sendRedirect("register.jsp?registered=1");
        } else {
            resp.sendRedirect("register.jsp?error=1");
        }

    }
}
