package chapter10.Interface;

public class SmartTelevision_03 {
	public static void main(String[] args) {

		SmartTelevision s1 = new SmartTelevision();
		s1.turnOn();
		s1.search("www.google.com");
		s1.setVolume(5);
		s1.turnOff();

		System.out.println("------------------");
		SmartTelevision s2 = new SmartTelevision();
		s2.turnOn();
		s2.search("www.naver.com");
		s2.setVolume(7);
		s2.turnOff();
		System.out.println("----------------------------");
		Remote rc = new SmartTelevision();
		rc.turnOn();
		rc.setVolume(5);
		rc.turnOff();
		System.out.println("--------------------");
		Searchable op = new SmartTelevision();

		op.search("배달의 민족");

	}
}
