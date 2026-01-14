package chapter13;

public class GeneralNoGenericMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// general
		GeneralNoGeneric general = new GeneralNoGeneric();

		// 정수형 배열(오토박싱)
		Integer[] Arr = { 50, 40, 30, 20, 10 };
		general.printIntArr(Arr);
		
		// 실수형 배열(오토박싱) 
		Double[] dArr = { 10.1, 20.1, 30.1, 40.1, 50.1 };
		general.printDoubleArr(dArr);
		
		// 문자형 배열(오토박싱)
		Character[] cArr = { 'A', 'B', 'C', 'D', 'E' };
		general.printCharArr(cArr);
	}

}
