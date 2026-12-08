package com.mariott.homeplanner.model;

public class Component {

	private long id;
	private String name;
	private Category category;
	private ComponentStatus status;
	private double price;
	
	public Component() {
		
	}
	public Component(long id, String name, Category category, ComponentStatus status, double price) {
		this.id=id;
		this.name=name;
		this.category=category;
		this.status=status;
		this.price=price;
	}
	
	public long getId() {
		return this.id;
	}
	public void setId(long id) {
		this.id=id;
	}
	
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name=name;
	}
	
	public Category getCategory() {
		return this.category;
	}
	public void setCategory(Category category) {
		this.category=category;
	}
	
	public ComponentStatus getStatus() {
		return this.status;
	}
	public void setStatus(ComponentStatus status) {
		this.status=status;
	}
	
	public double getPrice() {
		return this.price;
	}
	public void setPrice(double price) {
		this.price=price;
	}
	
}
