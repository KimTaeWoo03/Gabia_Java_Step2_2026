package chapter16;

public class ExceptionMain_01 {
	public static void main(String[] args) {
		
		String[] arr = { "soldesk", "up", "down" };

		for (int i = 0; i < arr.length; i++) {
			
			try {
				System.out.println(arr[i]);
			} catch (Exception e) {
				System.out.println("예외 발생");
				System.out.println(e.getMessage());
			}
		}

	}
}
