package com.mariott.homeplanner;

import com.mariott.homeplanner.model.Component;
import com.mariott.homeplanner.service.ComponentService;

import io.javalin.Javalin;

public class App {

	public static void main(String[] args) {
		
		ComponentService componentService = new ComponentService();
		
		
		Javalin app=Javalin.create(config -> {config.staticFiles.add("/public");}).start(7070);
		app.get("/components", ctx -> ctx.json(componentService.getAllComponents()));
		app.get("/budget", ctx -> ctx.json(componentService.calculateTotalCost()));
		app.post("/components", ctx -> {
			Component component= ctx.bodyAsClass(Component.class);
			componentService.addComponent(component);
			ctx.status(201).json(component);
			});
		
	}

}
