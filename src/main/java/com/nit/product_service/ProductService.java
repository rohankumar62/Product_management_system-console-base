package com.nit.product_service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.product_dao.ProductDAO;
import com.nit.product_model.Product;

@Service
public class ProductService 
{
	@Autowired
	private ProductDAO productDAO;
	
	
	// ✅ Add product
	public Product addProduct(Product p) throws SQLException{
		if(p.getPrice() <= 0) {
			throw new IllegalArgumentException("Price must be greter then zero");
		}
		
		productDAO.addProduct(p);
        return p; 
	}
	
	 // ✅ Get all products
	public List<Product> getAllProducts() throws SQLException {
        return productDAO.getAllProduct();
    }

    // ✅ Update product price
    public void updateProductPrice(long id, double newPrice) throws SQLException {
        if (newPrice <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        newPrice = Math.round(newPrice * 100.0) / 100.0;
        productDAO.updateProductPrice(id, newPrice);
    }

    // ✅ Delete product
    public void deleteProduct(long id) throws SQLException {
        productDAO.deleteProduct(id);
    }

}
