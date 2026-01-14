package chapter08;

public class Manager extends Employee {

	String department;

	public Manager(String name, int salary, String department) {
		super(name, salary);
		this.department = department;
	}

	@Override
	public void work() {
		// TODO Auto-generated method stub
		System.out.println(name + "팀장이()" +department+" 직원이 일하고 있습니다.");
	}
	public void approveLeave(String employeeName) {
		System.out.println(name + "팀장이()" + employeeName +" 부서의 휴가승인 ");	
	}
	

}
