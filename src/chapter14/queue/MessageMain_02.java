package chapter14.queue;

import java.util.LinkedList;
import java.util.Queue;

public class MessageMain_02 {
	public static void main(String[] args) {

		Queue<Message> messagesQueue = new LinkedList<Message>();		
		
		Message lee1 = new Message("send", "김우태");
		messagesQueue.offer(lee1);
		Message lee2 = new Message("sendSNS", "김때우");
		messagesQueue.offer(new Message("sendKaKa", "김타우"));
		
		while(!messagesQueue.isEmpty()) {
			Message message = messagesQueue.poll(); // 출력 Queue -> 선입선출 
			
			switch (message.command) {
			case "sendMail": {
				System.out.println(message.to + "님에게 메일 발송");
				break;
			}
			case "sendSNS ": {
				System.out.println(message.to + "님에게 sns 발송");
				break;
			}
			case "sendKaKa ": {
				System.out.println(message.to + "님에게 카톡 발송");
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + message);
			}//swich
		}//while
	
	}//main
}//class
