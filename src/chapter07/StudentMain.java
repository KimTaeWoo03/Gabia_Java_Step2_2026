package chapter07;

public class StudentMain {
	public static void main(String[] args) {

		//studentLee에 이수정으로 설정후 seriaNum과 StudnetName 출력
		
		Student_03 studentLee = new Student_03(); // studentID = 10001
		studentLee.setStudentName("이수정");
		System.out.println(studentLee.serialNum);
		System.out.println(studentLee.studentID);
		// studentLee.serialNum++;
		
		studentLee.studentID++;
		System.out.println();
		Student_03 studentKim = new Student_03();
		studentLee.setStudentName("김우성");
		
		//studentLee.studentID++;
		
		System.out.println();
		Student_03 studentgo = new Student_03();
		studentgo.setStudentName("고경수");
		System.out.println(studentgo.serialNum);
		System.out.println(studentgo.studentID);
		
	}
}
