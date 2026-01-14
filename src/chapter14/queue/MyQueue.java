package chapter14.queue;

import java.util.ArrayList;

public class MyQueue {
	// Q는 들어온 순서대로, 그 순서 그대로
	ArrayList<String> arrayQueue = new ArrayList<String>();

	public void enQueue(String string) {
		// TODO Auto-generated method stub
		arrayQueue.add(string);
	}

	public String deQueue() {
		int len = arrayQueue.size();

		if (len == 0) {
			System.out.println("큐가 비어있음");
			return null;
		}
		
		return (arrayQueue.remove(0));
	}

	@Override
	public String toString() {
		return arrayQueue.toString();
	}
	

}
