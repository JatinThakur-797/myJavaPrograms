package fileHandling;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Admin {
    String name = "Jatin";
    String passWord = "1234";
}

class CustomerDetails extends Accounts {
    public String name;
    public int age;
    public int id;
}

class Accounts {
    int balance;
    // CustomerDetails customer;

    // public Accounts(CustomerDetails customer) {
    // this.customer = customer;
    // }

    public void getDeposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Your amount is successfully deposited.");
        }
    }

    public void getWithdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Your amount is successfully withdrawn.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void showBalance() {
        System.out.println("Your account balance is " + balance);
    }
}

public class Bank {
    public static void main(String args[]) {

        String fileName = "Bank.txt";
        Scanner sc = new Scanner(System.in);

        try (FileWriter writer = new FileWriter(fileName)) {

            CustomerDetails customer = new CustomerDetails();

            System.out.println("Welcome to our Bank of India ");
            System.out.println("Please Create your Account!");
            System.out.print("\nEnter your name : ");
            customer.name = sc.nextLine();

            System.out.printf("Welcome Mr. %s \nPlease. Enter your age : ", customer.name);
            customer.age = sc.nextInt();

            System.out.print("Enter your id : ");
            customer.id = sc.nextInt();

            System.out.print("\nPlease Enter your First Deposite (Minimum : 5000): ");
            int deposite = sc.nextInt();
            int maxLimit = 3;
            do {
                maxLimit--;
                if (deposite < 5000) {
                    System.out.println();
                    System.out.println("Please follow the guideline of minimum 	balance ");

                    System.out.print("Please Again Enter your First Deposite 	(Minimum : 5000): ");
                    deposite = sc.nextInt();

                }
                if (maxLimit == 0) {
                    System.out.println("\nMaximum limit is reached to deposite Please try after sometime!");
                    return;
                }

            } while (deposite < 5000);

            customer.getDeposit(deposite);

            // Accounts account = new Accounts(customer);

            System.out.println("\nYour account is successfully opened!");
            writer.write("Name :" + customer.name + "\n");
            writer.write("Age :" + customer.age + "\n");
            writer.write("Name :" + customer.id + "\n");
            int accNo = (int) (Math.random() * 100000);
            writer.write("Account no :" + accNo);
            System.out.println("\nYour Account No is " + accNo);
            String ifsc = "BOI99";
            System.out.println("Your IFSC Code is " + ifsc);
            System.out.print("\nIf you want to any activity in your bank account to click('1') or not ('0'):");
            int logOut = sc.nextInt();

            if (logOut == 0) {
                System.out.println("\nYou Succesfully logout \nThankyou for visit");
                return;
            }

            System.out.println(
                    "\nIf you want to deposit click '0'\nto withdraw click '1'\nto view your balance click '2'");
            int response = sc.nextInt();

            if (response == 0) {
                System.out.print("Enter your amount to deposit: ");
                int amount = sc.nextInt();
                customer.getDeposit(amount);
                System.out.print("Check balance? (1 = yes / 0 = no): ");
                int check = sc.nextInt();
                if (check == 1)
                    customer.showBalance();
            } else if (response == 1) {
                System.out.print("Enter your amount to withdraw: ");
                int amount = sc.nextInt();
                customer.getWithdraw(amount);
                System.out.print("Check balance? (1 = yes / 0 = no): ");
                int check = sc.nextInt();
                if (check == 1)
                    customer.showBalance();
            } else {
                customer.showBalance();
            }
        } catch (IOException e) {
            System.out.println("Exception occured :" + e.getMessage());
        }
        sc.close();
    }
}
