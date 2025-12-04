package com.nit.product_model;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;


@Component
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Product {

	private long id;
	
	@NonNull
	private String name;
	
	@NonNull
	private Double price;
}
