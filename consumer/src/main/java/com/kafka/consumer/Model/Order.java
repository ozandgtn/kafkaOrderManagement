package com.kafka.consumer.Model;

import java.io.Serializable;

public class Order implements Serializable{
	
	private String foodName;
	private int pieces ;
	private double price ;
	private String address;
	
	public Order() {
	}
	
	public Order (String foodName , int pieces , double price , String address ) {
		this.foodName=foodName;
		this.pieces=pieces;
		this.price=price;
		this.address=address;
	}
	public String getFoodName() {
		return foodName;
	}

	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}

	public int getPieces() {
		return pieces;
	}

	public void setPieces(int pieces) {
		this.pieces = pieces;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	
	
	
	
	
}
