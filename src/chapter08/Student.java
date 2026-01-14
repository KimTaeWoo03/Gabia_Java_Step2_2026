package chapter08;

public class Student extends People{
	
	public int studentNo;
	
	public Student(String name, String ssn, int studentNo) {
		// TODO Auto-generated constructor stub
		super(name, ssn);
		this.studentNo = studentNo;
		
	}
	
}
