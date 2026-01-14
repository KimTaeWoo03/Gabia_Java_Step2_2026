package chapter10.Multilnterface;

public class RoundRobin implements Scheduler{

	@Override
	public void getNextCall() {
		System.out.println("순서 기달려");
		
	}

	@Override
	public void sendCallToAgent() {
		System.out.println("넘기기");
	}
	
}
