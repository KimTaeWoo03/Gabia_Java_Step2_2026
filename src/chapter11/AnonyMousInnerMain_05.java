package chapter11;

class OutterRun{
	
	//익명의 클래스
	Runnable getRunnable(int i) {
		int num=100;
		return new Runnable() {
			
			@Override
			public void run() {
				// 재정의 X
				System.out.println(i);
				System.out.println(num);
			}
		};
		
	}
}//OutterRun


public class AnonyMousInnerMain_05 {
	public static void main(String[] args) {
		OutterRun out = new OutterRun();
		
		out.getRunnable(10).run();

	}
}
