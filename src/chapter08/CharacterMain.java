package chapter08;

public class CharacterMain {

	public static void main(String[] args) {

		int power = 1;
		// 상속받지 않은 다른 애들은 들어오지못함 
		Character[] cha = { new Warrior(), new Mage()};
		
		for (Character c : cha ) {
			System.out.println("직업 : " + c.getClass().getSimpleName());
			System.out.println("파워 : " + c.attack(power));
		
		}
	}

}