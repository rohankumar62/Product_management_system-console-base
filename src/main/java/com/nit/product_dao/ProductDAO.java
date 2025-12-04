package com.nit.product_dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.product_model.Product;

@Repository
public class ProductDAO 
{
	@Autowired
	private DataSource dataSource;
	
	//SQL Query for CRUD operation
	private String Add_Product="INSERT INTO product(name, price) values(?,?)";
	private String ViewList_Product="SELECT * FROM product";
	private String Update_Product="UPDATE product SET price=? WHERE id=?";
	private String Delete_Product="DELETE FROM product WHERE id=?";
	
//Add product method in to database
	public void addProduct(Product product) {
		try(Connection connection = dataSource.getConnection();
				PreparedStatement ptstmt = connection.prepareStatement(Add_Product);)
		{
			ptstmt.setString(1, product.getName());
			ptstmt.setDouble(2, product.getPrice());
			int executeUpdate = ptstmt.executeUpdate();
			int id = getAllProduct().size()-1;
			
			if(executeUpdate>0)
				{
					System.out.println("Product added successfully.");
					System.out.println("Id assigned to product is "+id);
				}
			else System.out.println("Product failed to add.");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
//ViewAll details product method in to database
	public List<Product> getAllProduct() {
		
		//List of the product
		List<Product> productList = new ArrayList<>();
		
		try(Connection connection = dataSource.getConnection();
				PreparedStatement ptstmt = connection.prepareStatement(ViewList_Product);)
		{
			ResultSet executeQuery = ptstmt.executeQuery();
			while (executeQuery.next()) {
				Product product = new Product();
				product.setId(executeQuery.getLong("id"));
				product.setName(executeQuery.getString("name"));
				product.setPrice(executeQuery.getDouble("price"));
				productList.add(product);
			}
			
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return productList;
	}
	
	
//Update product details of  database
	public void updateProductPrice(long id, double newPrice) 
	{
		try(Connection connection = dataSource.getConnection();
				PreparedStatement ptstmt = connection.prepareStatement(Update_Product);)
		{
			ptstmt.setDouble(1, newPrice);
			ptstmt.setLong(2, id);
			int executeUpdate = ptstmt.executeUpdate();
			
			if(executeUpdate>0)System.out.println("Id "+id+" product updated successfully.");
			else System.out.println("Id "+id+" product failed to update.");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
		
//Update product details of  database
		public void deleteProduct(long id) 
		{
			try(Connection connection = dataSource.getConnection();
					PreparedStatement ptstmt = connection.prepareStatement(Delete_Product);)
			{
				ptstmt.setLong(1, id);
				int executeUpdate = ptstmt.executeUpdate();
				
				if(executeUpdate>0)System.out.println("Id "+id+" product deleted successfully.");
				else System.out.println("Id "+id+" product failed to delete.");
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
}
