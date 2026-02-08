package com.shop.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.shop.model.Category;

public class CategoryDao {

    public List<Category> getAllCategories() {

        List<Category> categories = new ArrayList<>();

        try {
            Connection con = DBUtil.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM categories");

            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                categories.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return categories;
    }
}