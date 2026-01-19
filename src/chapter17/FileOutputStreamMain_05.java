package chapter17;

import java.io.FileInputStream;

public class FileOutputStreamMain_05 {
	public static void main(String[] args) {

		// 파일 경로 설정
		String filePath = "outputstream.txt";
		

		// FileOutputStream : 데이터 쓰기
		try (FileInputStream fis = new FileInputStream(filePath)) {
			
			int byteDate;
			System.out.println("파일 내용");
			
			while((byteDate=fis.read()) != -1) {
				System.out.print((char)byteDate);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일 쓰는 도중 오류 발생" + e.getMessage());
		}

	}
}