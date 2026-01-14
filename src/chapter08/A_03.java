package chapter08;

public class A_03 {
	//protected -> 같은 패키지에서는 public 과 같음
	//다른 패키지에서는 private 와 같음 
	
	protected String field;
	
	// 생성자
	
	protected void method() {
		System.out.println("A Class");
		System.out.println(field);
		
	}
}
