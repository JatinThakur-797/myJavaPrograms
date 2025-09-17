package fileHandling;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Exercise {
    public static void main(String[] args) {
        
        String fileName = "exercise.txt";
        Scanner sc = new Scanner(System.in);
        
        try(FileWriter writer =  new FileWriter(fileName)){
            System.out.print("Enter a name :");
            String name = sc.nextLine();
            writer.write("Name :" + name + "\n");
            System.out.print("Enter a Id :");
            int id = sc.nextInt();
            writer.write("Id :" + id + "\n");
        }catch(IOException e){
            System.out.println("Exception occured :" + e.getMessage());
        }
sc.close();
    }

}
