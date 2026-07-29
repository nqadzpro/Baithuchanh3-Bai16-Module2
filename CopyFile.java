import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class CopyFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập file nguồn: ");
        String source = scanner.nextLine();
        System.out.print("Nhập file đích: ");
        String target = scanner.nextLine();
        File sourceFile = new File(source);
        File targetFile = new File(target);
        if (!sourceFile.exists()) {
            System.out.println("File nguồn không tồn tại");
            return;
        }
        if (targetFile.exists()) {
            System.out.println("File đích đã tồn tại");
            return;
        }
        try (
            FileInputStream input = new FileInputStream(sourceFile);
            FileOutputStream output = new FileOutputStream(targetFile) 
        ) {
            int data;
            int count = 0;
            while((data = input.read()) != -1) {
                output.write(data);
                count++;
            }
            System.out.println("Đã sao chép " + count + " byte.");
        } catch(IOException e) {
            System.err.println(e.getMessage());
        }
        scanner.close();
    }
}