package main.java.com.classwork.myproject1.customer;

public class PremiumCustomer extends Customer {
	private int discount;

	public PremiumCustomer(String name, String email, int discount) {
		super(name, email);
		this.discount = discount;
	}
	
	
	
}
