package myProject;

public class Items {
	
	public String code;
	public String name;
	public int quantity;
	
	public Items(String code, String name, int quantity) {
		this.code = code;
		this.name = name;
		this.quantity = quantity;
	}
	
	@Override
	public String toString() {
		return code + " | " + name + " | Qty = " + quantity;
	}
	}

