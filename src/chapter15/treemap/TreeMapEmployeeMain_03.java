package chapter15.treemap;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapEmployeeMain_03 {

	public static void main(String[] args) {

		// TreeMap 객체(employeeMap)

		TreeMap<String, Employee> emp = new TreeMap<>();
		
		// 직원의 id를 키로, employeeMap에 Employee 객체 5명추가
		emp.put(101, new Employee("Alice",30));
		emp.put("Bob", 92);
		emp.put("Alice", 85);
		emp.put("Charlie", 78);
		emp.put("Pato", 66);
		System.out.println("==학생==");
		
		for(Map.Entry<String, Employee> entry : emp.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		int employeeId = 103;
		System.out.println(employeeId);
	}	

}
