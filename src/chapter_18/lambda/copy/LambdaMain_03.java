package chapter_18.lambda.copy;

interface MyFunctionInterface {

	void showMsg(String message);
}

public class LambdaMain_03 {

	public static void main(String[] args) {

		MyFunctionInterface f = s -> System.out.println(s);

		// #1
		f.showMsg("Lambda 생성");

		// #2
		showMsg(f);
	}

	public static void showMsg(MyFunctionInterface f) {
		f.showMsg("매개 변수로 사용되는 람다식");

	
	}
}
