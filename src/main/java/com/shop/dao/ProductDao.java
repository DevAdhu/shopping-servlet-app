package com.shop.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.shop.model.Product;

public class ProductDao {

	public List<Product> getAllProducts() {

	    List<Product> list = new ArrayList<>();

	    try {
	        Connection con = DBUtil.getConnection();
	        Statement st = con.createStatement();

	        ResultSet rs = st.executeQuery(
	            "SELECT p.*, c.name AS category_name " +
	            "FROM products p " +
	            "JOIN categories c ON p.category_id = c.id"
	        );

	        while (rs.next()) {
	            Product p = new Product();
	            p.setId(rs.getInt("id"));
	            p.setName(rs.getString("name"));
	            p.setDescription(rs.getString("description"));
	            p.setPrice(rs.getDouble("price"));
	            p.setStock(rs.getInt("stock"));
	            p.setCategoryName(rs.getString("category_name")); // 👈 important
	            p.setImage(rs.getString("image"));


	            list.add(p);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
}