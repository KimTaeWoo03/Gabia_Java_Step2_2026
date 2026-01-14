package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorEmployeMain_04 {
	public static void main(String[] args) {

		// Employee
		List<Employee> employees = new ArrayList<Employee>();

		employees.add(new Employee("Kim", 23));
		employees.add(new Employee("Lee", 25));
		employees.add(new Employee("Park", 31));

		Collections.sort(employees, new NameComparator());

		System.out.println("이름을 기준으로 오름차순 정렬 ");
		for (Employee employee : employees) {
			System.out.println(employee);
		}
		Collections.sort(employees, new AgeComparator());

		System.out.println("나이를 기준으로 오름차순 정렬 ");
		for (Employee employee :employees) {
			System.out.println(employee);
		}

	}
}