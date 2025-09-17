package fileHandling;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFileScanner {
    public static void main(String[] args) {
        try {
            File file = new File("\\Desktop\\html\\amozon\\images\\example.txt\"");
            Scanner sc = new Scanner(file);
            System.out.println(file.getAbsolutePath());
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
