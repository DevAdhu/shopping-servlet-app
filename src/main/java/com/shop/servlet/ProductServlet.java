package com.shop.servlet;

import com.shop.dao.CategoryDao;
import com.shop.dao.ProductDao;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class ProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        ProductDao productDao = new ProductDao();
        CategoryDao categoryDao = new CategoryDao();

        req.setAttribute("products", productDao.getAllProducts());
        req.setAttribute("categories", categoryDao.getAllCategories());

        req.getRequestDispatcher("products.jsp").forward(req, resp);
    }
}
