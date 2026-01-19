package chapter17;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileIOSreamMain_06 {
	public static void main(String[] args) {

		String[] data = { "Hello, world!", "This is a test.", "Java I/O is interesting!" };
		String filePath = "IOStream.txt";
		
		try (FileOutputStream fos = new FileOutputStream(filePath)) {

			fos.write(data.length);
			System.out.println("내용을 파일에 저장되었습니다.");

		} catch (IOException e) {
			e.printStackTrace();
			
		}

	}
}
