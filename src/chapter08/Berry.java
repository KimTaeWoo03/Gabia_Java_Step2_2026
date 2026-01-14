package chapter08;

// 상속 키워드 extends
public class Berry extends Fruit{

	private String sort; // 분류
	private String season; // 분류
	private String name; // 분류
	private String size; // 계절과일

	// 초기화 메서드
	public void Set2(String a, String b) {
		sort = a;
		season = b;
	}

	public void Disp2() {
		System.out.println("과일이름: " + name);
		System.out.println("크기: " + size);
	}

}
