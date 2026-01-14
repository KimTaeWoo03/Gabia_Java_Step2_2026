package chapter07;

import java.util.Scanner;

public class Guide {

	// 멤버변수
	static String point;
	Guest[] guest; // String [] str = new String[5];
	Scanner scan;

	// 생성자 (클래스이름)
	public Guide() {
		// TODO Auto-generated constructor stub
	}

	public Guide(int n) {
		// TODO Auto-generated constructor stub
		// 목적지

		point = "발리";

		// 관광객수 만큼 메모리 참조공간확보
		guest = new Guest[n]; // null // (배치)
		//null 대신 객체 선언
		
		
		//초기화
		for(int i=0; i<n; i++) {
			guest[i] = new Guest(); // 넣기
		}//for
		
	}//Guide

	//getter
	public static String getPoint() {
		return point;
	}
}
