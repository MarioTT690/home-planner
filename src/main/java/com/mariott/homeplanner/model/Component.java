package com.mariott.homeplanner.model;

public class Component {

	private long id;
	private String name;
	private String brand;
	private String model;
	private Category category;
	private ComponentStatus status;
	private Double price;
	private int x;
	private int y;
	private DeviceType type;
	private String image;
	
	
	public Component() {
		
	}
	
	public Component(long id, String name,String brand, String model, Category category,ComponentStatus status, Double price, int x, int y, DeviceType type, String image) {
		this.id=id;
		this.name=name;
		this.brand=brand;
		this.model=model;
		this.category=category;
		this.status=status;
		this.price=price;
		this.x=x;
		this.y=y;
		this.type=type;
		
	}
	/*Getters & Setters*/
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
	
	public String getBrand() {
		return this.brand;
	}
	public void setBrand(String brand) {
		this.brand=brand;
	}
	
	public String getModel() {
		return this.model;
	}
	public void setModel(String model) {
		this.model=model;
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
	
	public Double getPrice() {
		return this.price;
	}
	public void setPrice(Double price) {
		this.price=price;
	}
	
	public int getX() {
		return this.x;
	}
	public void setX(int x) {
		this.x = x;
	}
	
	public int getY() {
		return this.y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	public DeviceType getType() {
		return this.type;
	}
	public void setType(DeviceType type) {
		this.type=type;
	}
	
	public String getImage() {
		return this.image;
	}
	public void setImage(String image) {
		this.image=image;
	}
	
}
