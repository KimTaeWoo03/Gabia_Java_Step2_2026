package chapter08;

public class ApplianceMain_05 {
	public static void main(String[] args) {

		
		Washer washer = new Washer("ABC");
		
		washer.turnOn();
		
		
		
		//TV tv = new TV("apple");
		
	//	tv.turnOn();
	
		Appliance[] list = new Appliance[3];
		list[0]=new Washer("LG");
		list[1]=new Washer("SAMSUNG");
		list[2]=new Washer("APPLE");
		
		for(Appliance a: list) {
			a.turnOff();
		}
	}
}

