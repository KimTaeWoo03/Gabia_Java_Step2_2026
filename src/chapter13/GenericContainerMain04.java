package chapter13;

public class GenericContainerMain04 {
	public static void main(String[] args) {
		// 문자열 아이템을 저장하는 객체(stringContainer)

		GenericContainer<String> stringContainer1 = new GenericContainer<String>(5);

		stringContainer1.addItem("Apple");
		stringContainer1.addItem("Banana");
		stringContainer1.addItem("Cherry");
		stringContainer1.printItems();

		// 타입제한으로 사용 불가능
		// String[] intArray = {"1", "2", "3", "4", "5"};
		// System.out.println("Sum of String array" +
		// stringContainer1.sum(stringArray));

		GenericContainer<Integer> integerContainer = new GenericContainer<Integer>(5);

		integerContainer.addItem(10);
		integerContainer.addItem(20);
		integerContainer.addItem(30);
		integerContainer.printItems();
		
		Integer[] intArray = { 1, 2, 3, 4, 5};
		System.out.println("Sum of int array: " + integerContainer.sum(intArray));

		GenericContainer<Double> doubleContainer1 = new GenericContainer<Double>(5);

		doubleContainer1.addItem(3.14);
		doubleContainer1.addItem(10.2);
		doubleContainer1.addItem(40.2);
		doubleContainer1.printItems();

		Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4, 5.5 };
	}
}