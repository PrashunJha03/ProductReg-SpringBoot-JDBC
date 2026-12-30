package com.cdac.product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.stereotype.Repository;

@Repository
public class ProductDAO {
	
	private final DataSource ds;

	ProductDAO(DataSource ds) {
		this.ds = ds;
	}
	
	public int insertProduct(Product p)
	{
		int result = 0;
		
		try {
			
		Connection con = ds.getConnection();
		String sql = "Insert into product(pname, price, quantity) values (?,?,?)";
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1, p.getPname());
		ps.setDouble(2, p.getPrice());
		ps.setInt(3, p.getQuantity());
		
		result = ps.executeUpdate();
		
		ps.close();
		con.close();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		return result;
		
	}
	
	public List<Product> getAllProducts()
	{
		
		List<Product> products = new ArrayList<Product>();
		
		try {
			 Connection con = ds.getConnection();

	            String sql = "SELECT * FROM product";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                Product p = new Product();

	                p.setPid(rs.getInt("pid"));
	                p.setPname(rs.getString("pname"));
	                p.setPrice(rs.getDouble("price"));
	                p.setQuantity(rs.getInt("quantity"));

	                products.add(p);
		}
					
	     rs.close();
	     ps.close();
	     con.close();
	    }
		
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return products;
	}
}

