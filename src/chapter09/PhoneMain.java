package chapter09;

public class PhoneMain {
	public static void main(String[] args) {

	// 추상 클래스 이므로 객체 생성 x
		
	
	SmartPhone smartPhone=new SmartPhone("김우태");	
		
		
	System.out.println(smartPhone.owner);
	System.out.println();
	smartPhone.turnOn();
	System.out.println();
	smartPhone.intersearch();
	System.out.println();
	smartPhone.turnOff();
	
	}
}
