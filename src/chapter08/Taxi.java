package chapter08;

public class Taxi extends Vehicle {

	private int taxiNum = 1005;
	
	public Taxi() {
		System.out.println("Taxi");
	}

	@Override
	public void run() {
		System.out.println(taxiNum + "번 택시가 달립니다.");
	
	}
	

}
