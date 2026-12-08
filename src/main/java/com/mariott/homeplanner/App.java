package com.mariott.homeplanner;

import java.util.ArrayList;
import java.util.List;

import com.mariott.homeplanner.model.Category;
import com.mariott.homeplanner.model.Component;
import com.mariott.homeplanner.model.ComponentStatus;

import io.javalin.Javalin;

public class App {

	public static void main(String[] args) {
		List<Component> componentStorage = new ArrayList<Component>();
		
		Component router = new Component(1,"Router", "Asus", "RT-N12E", Category.NETWORK, ComponentStatus.IDEA, 27.00 );
		Component networkSwitch = new Component(2,"Switch", "TP-Link", "TL-SG105", Category.NETWORK, ComponentStatus.PLANNED, 16.11);
		Component modem = new Component(3,"Modem", "UniFi", "UniFi 5G MAX", Category.NETWORK, ComponentStatus.INSTALLED, 359.00);
		
		
		componentStorage.add(router);
		componentStorage.add(networkSwitch);
		componentStorage.add(modem);
		
		Javalin app=Javalin.create().start(7070);
		app.get("/components", ctx -> ctx.json(componentStorage));
		
	}

}
