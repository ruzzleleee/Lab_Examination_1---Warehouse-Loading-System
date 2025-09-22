package myProject;

public class Trucks {
	
	public String plate;
	public String driver;
	
	public Trucks(String plate, String driver) {
		this.plate = plate;
		this.driver = driver;
	}
	@Override
	public String toString() {
		return plate + " | " + driver;
	}

}
