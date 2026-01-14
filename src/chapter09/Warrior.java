package chapter09;

public class Warrior extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("안면강타");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("뼈 박살");
		
	}
	

}
