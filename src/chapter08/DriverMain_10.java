package chapter08;

public class DriverMain_10 {

	public static void main(String[] args) {

		Driver driver = new Driver();
		// Vehicle vehicleBus = new Bus();
		driver.drive(new Bus());
		
		Taxi taxi = new Taxi();
		
		Driver driver2 = new Driver();
		driver.drive(new Taxi());

	}

}
