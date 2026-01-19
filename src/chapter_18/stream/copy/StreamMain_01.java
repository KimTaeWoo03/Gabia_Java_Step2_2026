package chapter_18.stream.copy;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class StreamMain_01 {

	public static void main(String[] args) {
		// 외우기 !
	
		List<String> names = Arrays.asList("장원준", "강나연", "김재형", "허시현","김나경","김태우");
		
		//길이가 3이상인 이름을 대문자로 바꾸고 정렬하여 출력
		names.stream().filter(name -> name.length() >=3).map(String::toUpperCase).sorted()
		//sorted 정렬
				.forEach(System.out::println);
	}
}
