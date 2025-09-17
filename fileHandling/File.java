package fileHandling;

import java.io.FileWriter;

import java.io.IOException;

import java.util.Scanner;

class File {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "Jatin-Thakur.txt";
        try {
            FileWriter writer = new FileWriter(fileName);
            System.out.print("Enter your name :");
            String name = sc.next();

            writer.write("My name is " + name);
            writer.flush();
            writer.close();
            System.out.println("File created succesfull");
        } catch (IOException exception) {
            System.out.println("Exception occupied :" + exception.getMessage());
        }
sc.close();
    }
}
