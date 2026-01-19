package chapter16;

public class ExceptionMain_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int val = 50;
		int son = 0;

		try {
			System.out.println(val / son);
		} catch (NumberFormatException | ArithmeticException nae) {
			System.out.println("0이 아닌 숫자로만 입력해주세요");
		} catch (Exception e) {
			System.out.println("예외 처리");
		}
		System.out.println("Program 종료");

	}

}
