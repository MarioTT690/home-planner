package com.mariott.homeplanner.service;

import java.util.ArrayList;
import java.util.List;

import com.mariott.homeplanner.model.Category;
import com.mariott.homeplanner.model.Component;
import com.mariott.homeplanner.model.ComponentStatus;

public class ComponentService {

	List<Component> componentStorage;
	
	public ComponentService() {
		componentStorage = new ArrayList<Component>();
		Component router = new Component(1,"Router", "Asus", "RT-N12E", Category.NETWORK, ComponentStatus.IDEA, 27.00 );
		Component networkSwitch = new Component(2,"Switch", "TP-Link", "TL-SG105", Category.NETWORK, ComponentStatus.PLANNED, 16.11);
		Component modem = new Component(3,"Modem", "UniFi", "UniFi 5G MAX", Category.NETWORK, ComponentStatus.INSTALLED, 359.00);
		
		
		componentStorage.add(router);
		componentStorage.add(networkSwitch);
		componentStorage.add(modem);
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
}
