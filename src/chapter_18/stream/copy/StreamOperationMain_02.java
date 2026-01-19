package chapter_18.stream.copy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamOperationMain_02 {
	public static void main(String[] args) {

		List<String> list = Arrays.asList("Sophia", "Emma", "Olivia", "Isabella", "Mia");

		Stream<String> stream = list.stream();
		// 중간연산 sorted() 수행 후 최종연산 : forEach
		stream.sorted().forEach(System.out::println);

		// 에러 : stream 일회용
		// 중간연산 sorted() 수행 후 최종연산 : forEach
		// stream.filter(s -> s.contains("m")).forEach(System.out::println);

		System.out.println();
		System.out.println("m or M 이 들어간 이름 출력");
		Stream<String> stream1 = list.stream();
		list.stream().filter(s -> s.toUpperCase().contains("M")).forEach(System.out::println);

		System.out.println();
		System.out.println("이름 길이가 5자 이상인 이름 출력");
		Stream<String> stream2 = list.stream();
		list.stream().filter(o -> o.length() >= 5).forEach(System.out::println);
		// --------------------------------------------------------------
		
		int arr[] = { 39, 58, 88, 56, 77, 99, 23 };
		
		// 오름차순 정렬 후 출력
		System.out.println("오름차순 정렬 후 출력");
		Arrays.stream(arr).sorted().forEach(System.out::println);
		
		
		System.out.println("----------------------------------------------");
		
		// 짝수 출력(filter() && )
		System.out.println("짝수 출력");
		Arrays.stream(arr).sorted().filter(i -> i %2==0)
		.forEach(System.out::println);
		
		
		System.out.println("------------------------------------------------");
		// 배수(filter)) &&
		System.out.println("2의 배수도 아니고, 3의 배수도 아닌 숫자 출력"); // ?
		Arrays.stream(arr).sorted().filter(t -> t%2!=0 && t%3!=0)
		.forEach(System.out::println);
	
	}

}