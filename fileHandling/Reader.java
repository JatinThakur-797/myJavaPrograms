package fileHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

class Reader {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a name of File :");
        String flieName = input.next();
        
        
        try(FileReader reader = new FileReader(flieName)){
            int read = 0 ;
            do{
                read = reader.read();
                System.out.print((char)read);
            }while(read!=-1);
        }
        catch(FileNotFoundException exception){
            System.out.println("File not Found");
        }
        catch(IOException e){
            System.out.println("Exception occured :"
            + e.getMessage());
        }
        input.close();
    }
}
