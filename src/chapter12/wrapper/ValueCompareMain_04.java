package chapter12.wrapper;

public class ValueCompareMain_04 {
	public static void main(String[] args) {
		// 오토박싱의 범위
		System.out.println("[-128 ~ 127초과할 경우]");
		Integer obj1 = 300; // 4byte=32bit
		Integer obj2 = 300;

		// 주소비교
		System.out.println("==결과: " + (obj1 == obj2)); // 안의 데이터가 아닌 외부주소로 판단
		System.out.println("==언박싱 후 결과 : " + (obj1.intValue() == obj2.intValue())); // 안의 데이토로 판단(intValue)

		System.out.println("[-128 ~ 127범위내인 경우]");
		Integer obj3 = 100; // 4byte=32bit
		Integer obj4 = 100;

		// 주소비교(1byte내에서는 캐싱*(cashe)되어 같은 객체를 사용한다
		System.out.println("==결과: " + (obj3 == obj4)); // 안의 데이터가 아닌 외부주소로 판단
		System.out.println("==언박싱 후 결과 : " + (obj3.intValue() == obj4.intValue())); // 안의 데이토로 판단(intValue)
		System.out.println("==언박싱 후 결과 : " + (obj3.equals(obj4))); // 안의 데이토로 판단(intValue)
	}
}
