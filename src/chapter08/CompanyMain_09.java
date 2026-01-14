package chapter08;

public class CompanyMain_09 {

	public static void main(String[] args) {
		
		//Employee 객체 생성후 메서드 사용
		Employee employee = new Employee("김우태", 5000);
		employee.work();	
		employee.getInfo();
		
		System.out.println();
		//Manager 객체 생성후 메서드 사용
		Manager maneger = new Manager("김 총",5000,"");
		maneger.work();
		maneger.getInfo();
		maneger.approveLeave("고직원"); // <- 추가
		// 상속개념이 보이게 객체 생성후 메서드 사용(Employee와 Manager 교집합 기능만)
		Employee emp2 = new Employee("고팀장", 5000);
		employee.work();
		maneger.getInfo();
		
		//emp2.approveLeave();//컴파일 에러(객체의 주제 Employee 타입으로 간주)
		
	}
}
