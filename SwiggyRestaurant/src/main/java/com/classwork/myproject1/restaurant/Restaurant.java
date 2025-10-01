package main.java.com.classwork.myproject1.restaurant;
import java.util.ArrayList;
import java.util.List;

import main.java.com.classwork.myproject1.menuitem.MenuItem;

public class Restaurant {

	private long id;
	private String restaurantName;
	private List<MenuItem> menuItems = new ArrayList<>();
	
	public Restaurant(long id, String restaurantName) {
		this.id = id;
		this.restaurantName = restaurantName;
	}
	
	public long getId() {
		return id;
	}
	
	public String getName() {
		return restaurantName;
	}
	
	public List<MenuItem> getMenuItems(){
		return menuItems;
	}
	
	public void setName(String newName) {
		this.restaurantName = newName;
	}
	
	public void addMenuItem(MenuItem menuItem) {
		this.menuItems.add(menuItem);
		System.out.println(menuItem + " has been added to the menu.");
	}
//	Holding off on removing menuItem.
}
