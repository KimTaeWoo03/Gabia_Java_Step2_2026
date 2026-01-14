package chapter12.string;

public class StringEquals_03 {
	public static void main(String[] args) {

		String strVar1 = new String("김우태"); // 메모리 : heap
		String strVar2 = "김우태"; // 상수풀 (JVM에서 특별관리하는 메모리 영역->Constant pool)

		// 외부 메모리 주소 비교
		if (strVar1 == strVar2) {
			System.out.println("같은 String 객체");
		} else {
			System.out.println("다른 String 객체");
		}
		// 내부 메모리 주소 비교
		if (strVar1.equals(strVar2)) {
			System.out.println("같은 String 객체");
		} else {
			System.out.println("다른 String 객체");
		}
		String str1 = new String("test");
		String str2 = new String("test");
		System.out.println(str1 == str2); // heap
		System.out.println(str1.equals(str2)); // Data 로 재정의
		
		System.out.println();
		
		String str = "abc";
		String str3 = "abc";
		System.out.println(str == str3);
		System.out.println(str.equals(str3)); // 상수에선 내용
		
		System.out.println();
		
		Integer i1 = new Integer(100);
		Integer i2 = new Integer(100);
		System.out.println(i1==i2);
		System.out.println(i1.equals(i2));
	
	
	
	
	
	
	
	}
}
