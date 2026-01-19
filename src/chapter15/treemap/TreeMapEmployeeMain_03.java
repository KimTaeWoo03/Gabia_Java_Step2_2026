package chapter15.treemap;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapEmployeeMain_03 {

	public static void main(String[] args) {

		// TreeMap 객체(employeeMap)

		// 1. Key는 String(ID), Value는 Employee 객체로 선언
		TreeMap<String, Employee> emp = new TreeMap<>();
				
		// 2. 직원의 ID를 문자열 키로 사용하고, 뒤에는 Employee 객체를 생성해서 넣습니다.
		emp.put("101", new Employee("Alice", 30));
		emp.put("102", new Employee("Bob", 25));
		emp.put("103", new Employee("Charlie", 35));
		emp.put("104", new Employee("Pato", 28));
		emp.put("105", new Employee("James", 40));

		System.out.println("== 직원 목록 (ID순 정렬) ==");
		// TreeMap은 Key인 ID를 기준으로 자동 정렬됩니다.
		System.out.println(emp);
		
		for(Map.Entry<String, Employee> entry : emp.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		int employeeId = 103;
		System.out.println(employeeId);
	}	

}
