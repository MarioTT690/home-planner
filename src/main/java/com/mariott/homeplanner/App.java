package com.mariott.homeplanner;

import com.mariott.homeplanner.model.Component;
import com.mariott.homeplanner.service.ComponentService;

import io.javalin.Javalin;

public class App {

	public static void main(String[] args) {
		
		ComponentService componentService = new ComponentService();
		
		
		Javalin.create(config -> {
			config.staticFiles.add("/public");
			config.routes.put("/components/{id}", ctx -> {
				long paramId = Long.parseLong(ctx.pathParam("id"));
				Component componentCTX = ctx.bodyAsClass(Component.class);
				componentService.updatePosition(paramId, componentCTX.getX(), componentCTX.getY());
				ctx.status(204);
			});
			config.routes.get("/components", ctx -> ctx.json(componentService.getAllComponents()));
			config.routes.get("/budget", ctx -> ctx.json(componentService.calculateTotalCost()));
			config.routes.post("/components", ctx -> {
				Component component = ctx.bodyAsClass(Component.class);
				componentService.addComponent(component);
				ctx.status(201).json(component);
			});
		}).start(7070);
		
		
	}

}
