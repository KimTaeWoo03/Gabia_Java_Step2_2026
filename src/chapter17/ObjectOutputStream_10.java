package chapter17;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;

//Serializable:직렬화(네트웍을 통해 바이너리로 형변환)
class Person implements Serializable {

	private String name;
	private int age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "이름: " + name + ", 나이: " + age;
	}
}

public class ObjectOutputStream_10 {
	public static void main(String[] args)throws ObjectOutputStream(new FileOutputStream){
		String filePath = "person.dat";

	try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))){
		
		Person person = new Person("치토스", 5);
		oos.writeObject(person);
		System.out.println("객체가 성공적으로 저장되었습니다.");
	} catch (Exception e) {
		
	}//try
	
	
				
	}//main
}
