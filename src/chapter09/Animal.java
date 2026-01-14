package chapter09;

public abstract class Animal {

	public String kind;
	
	public void breathe() {
		System.out.println("숨 쉼");
	}
	// 추상 메서드
	public abstract void sound();
}
