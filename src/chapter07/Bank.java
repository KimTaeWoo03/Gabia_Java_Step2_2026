package chapter07;

public class Bank {
	
	private String point; // 지점명
	private String tel; // 전화번호
	static float interst; // 은행이자

	// 결과 출력 메서드
	public Bank(String tel, String point) {
		this.tel = tel;
		this.point = point;
	}

	public void getBank() {
		System.out.println("지점: " + point + "\n" + "전화번호: " + tel + "\n은행이자: " + interst);

	}

}
