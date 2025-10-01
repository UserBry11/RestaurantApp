package main.java.com.classwork.myproject1.menuitem;

public class MenuItem {
	private long id;
	private String name;
	private double price;
	
	public MenuItem(long id, String name, double price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public long getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}

}
