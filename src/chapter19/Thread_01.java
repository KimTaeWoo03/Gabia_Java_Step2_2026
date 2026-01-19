package chapter19;

public class Thread_01 extends Thread {

	@Override
	public void run() {

		Thread_02 t1 = new Thread_02(); // 0~9 temp배열방

		t1.start(); // Thread1: 소요시간 10초

		
		// Thread2
		try {
			Thread.sleep(11000); //11초
			System.out.println("프로그램 종료");
		} catch (Exception e) {
			e.printStackTrace();

			
		}
	}

}
