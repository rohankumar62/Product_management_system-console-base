package com.nit.product_controller;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;

import com.nit.product_model.Product;
import com.nit.product_service.ProductService;

@Controller("pro")
public class ProductController implements CommandLineRunner {

	@Autowired
	private ProductService productService;
	
	@Override
	public void run(String... args) {
		
		Scanner sc = new Scanner(System.in);
		try {
			while (true) {
				System.out.println("\n==== Product Menu ===");
				System.out.println("1. Add Product");
				System.out.println("2. List All Products");
				System.out.println("3. Update Product Price");
				System.out.println("4. Delete Product");
				System.out.println("5. Exit");
				System.out.print("Choose option: ");

				int choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {
				case 1:
					System.out.println("Enter product name : ");
					String name = sc.nextLine();
					System.out.println("Enter product price : ");
					double price = sc.nextDouble();

					Product product = new Product();
					product.setName(name);
					product.setPrice(price);
					productService.addProduct(product);

					break;

				case 2:
					List<Product> products = productService.getAllProducts();
					System.out.println("\n=== Products ===");
					for (Product prod : products) {
						System.out.println(prod.getId() + " - " + prod.getName() + " - " + prod.getPrice());
					}
					break;

				case 3:
					System.out.println("Enter product id : ");
					long id = sc.nextLong();
					System.out.println("Enter product new price : ");
					double newPrice = sc.nextDouble();
					productService.updateProductPrice(id, newPrice);
					break;

				case 4:
					System.out.println("Enter product id : ");
					id = sc.nextLong();
					productService.deleteProduct(id);
					break;

				case 5:
					System.out.println("Exiting...");
					sc.close();
					return;

				default:
					System.out.println("Invalid choice. Try again.");
				}
			}
		}

		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
