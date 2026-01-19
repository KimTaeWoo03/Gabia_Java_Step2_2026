package chapter17;

import java.io.*;

public class FileCopyMain_08 {
    public static void main(String[] args) {
        String sourceFilePath = "source01.txt";
        String destFilePathWithoutBuffer = "dest_without_buffer.txt";
        String destFilePathWithBuffer = "dest_with_buffer.txt";

        // 1. 테스트용 10MB 파일 생성
        createTestFile(sourceFilePath, 1024 * 1024 * 10);

        // 2. 버퍼 없이 복사 테스트
        long startTime = System.nanoTime();
        copyWithoutBuffer(sourceFilePath, destFilePathWithoutBuffer);
        long endTime = System.nanoTime();
        System.out.println("버퍼 미사용 소요 시간: " + (endTime - startTime) / 1_000_000 + "ms");

        // 3. 버퍼 사용하여 복사 테스트
        startTime = System.nanoTime();
        copyWithBuffer(sourceFilePath, destFilePathWithBuffer);
        endTime = System.nanoTime();
        System.out.println("버퍼 사용 소요 시간: " + (endTime - startTime) / 1_000_000 + "ms");
    }

    // [메서드 1] 버퍼 없이 복사
    public static void copyWithoutBuffer(String source, String dest) {
        // try (...) 안에 선언하면 작업 후 자동으로 파일을 닫아줍니다.
        try (FileInputStream fis = new FileInputStream(source); 
             FileOutputStream fos = new FileOutputStream(dest)) {
            int data;
            while ((data = fis.read()) != -1) { // 1바이트씩 읽고 쓰기 (느림)
                fos.write(data);
            }
        } catch (Exception e) {
            System.out.println("복사 중 오류: " + e.getMessage());
        }
    }

    // [메서드 2] 버퍼 사용하여 복사 
    public static void copyWithBuffer(String source, String dest) {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {
            
            byte[] buffer = new byte[1024]; // 8KB 크기의 양동이 준비
            int bytesRead;
            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }
            bos.flush(); // 남은 데이터를 싹 밀어넣기
        } catch (Exception e) {
            System.out.println("버퍼 복사 중 오류: " + e.getMessage());
        }
    }
    public static void createTestFile(String filePath, int sizeInBytes) {
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            byte[] data = new byte[1024];
            for (int i = 0; i < sizeInBytes / 1024; i++) {
                fos.write(data);
            }
        } catch (Exception e) {
            System.out.println("파일 생성 오류: " + e.getMessage());
        }
    }
}