package chapter09;

public class Mage extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("눈 던지기");
	}

	@Override
	protected void useUItimate() {
		System.out.println("눈덩이 던지기");
	}
}
