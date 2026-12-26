package com.mariott.homeplanner.service;

import java.util.ArrayList;
import java.util.List;

import com.mariott.homeplanner.model.Category;
import com.mariott.homeplanner.model.Component;
import com.mariott.homeplanner.model.ComponentStatus;
import com.mariott.homeplanner.model.DeviceType;

public class ComponentService {

	private List<Component> componentStorage;
	private long nextId=1;
	
	
	public ComponentService() {
		componentStorage = new ArrayList<Component>();
		Component router = new Component(0,"Router", "Asus", "RT-N12E", Category.NETWORK, ComponentStatus.IDEA, 27.00,0,0, DeviceType.ROUTER, null );
		Component networkSwitch = new Component(0,"Switch", "TP-Link", "TL-SG105", Category.NETWORK, ComponentStatus.PLANNED, 16.11,0,0, DeviceType.SWITCH, null);
		Component modem = new Component(0,"Modem", "UniFi", "UniFi 5G MAX", Category.NETWORK, ComponentStatus.INSTALLED, 359.00,0,0, DeviceType.MODEM, null);
		
		
		addComponent(router);
		addComponent(networkSwitch);
		addComponent(modem);
	}
	
	public List<Component> getAllComponents(){
		return componentStorage;
	}
	
	public double calculateTotalCost() {
		double totalCost=0.00;
		for(Component c: componentStorage) {
			if(c.getPrice()!=null) {
			totalCost+=c.getPrice();
			}
		}
		return totalCost;
	}
	public Component addComponent(Component component) {
		component.setId(nextId);
		nextId++;
		componentStorage.add(component);
		return component;
	}
	
	public void updatePosition(long id, int x, int y){
		for(Component c:componentStorage) {
			if(c.getId()==id) {
				c.setX(x);
				c.setY(y);
				return;
			}
			
		}
	}
}
