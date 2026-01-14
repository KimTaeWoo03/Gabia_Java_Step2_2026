package chapter09;

public class CarMain_05 {
	public static void main(String[] args) {

		
		//방법1
		
		/* Car c1 = new AICar();
		Car c2 = new ManualCar();
		
		c1.drive();
		c1.startCar();
		
		System.out.println("-----------------");
		
		c2.drive();
		c2.startCar();
		*/
		
		//방법2 (효율성 up)
		
		method(new AICar());
		method(new ManualCar());
	}
	public static void method(Car car) {
		car.drive();
		car.startCar();
		car.stop();
	}
}
