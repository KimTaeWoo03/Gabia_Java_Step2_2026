package chapter19;

public class ThreadMain_01 {
	public static void main(String[] args) {

		Thread_01 t = new Thread_01();
		t.run(); //run()
		// t.run(); // 독립적인 공간은 있지만 스레드 역할은 할 수 잆다.
		
		System.out.println("main end");
		
	
	}
}
