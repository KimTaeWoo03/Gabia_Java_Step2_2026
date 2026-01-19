package chapter_18.lambda.copy;

public class AddMain_01 {
	public static void main(String[] args) {
		
		// Lambda : 메서드 이름이 없음 -> 매개변수를 활용한 수행문만 존재
		// 생략 Add addF = new();
		
		Add addF = (x , y) -> x+y;
		
		System.out.println(addF.add(3, 5));
	
	
	}
	
	
}
