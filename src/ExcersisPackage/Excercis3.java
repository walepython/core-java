package ExcersisPackage;

import java.util.Scanner;





public class Excercis3 {

    static double balance = 0;


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        do{
            System.out.println("Main Menu");
            System.out.println("----------");
            System.out.println(" 1. View Balance ");
            System.out.println(" 2. Deposit ");
            System.out.println(" 3. Withdraw ");
            System.out.println(" 4. Exit ");
            System.out.print("Enter a choice (1 - 4)");

            choice = input.nextInt();

            if(choice == 1){
                checkbalance();
                pause(input);
            }
            else if (choice == 2) {
                deposite();
                pause(input);
            }
            else if (choice == 3) {
                withdraw();
                pause(input);
            }else if (choice == 4){
                System.out.println(" thanks for banking with us");
            }


        }while (choice != 4);

        input.close();

    }

    private static void pause(Scanner input) {
        System.out.println("\npress any key to continue....");
        input.nextLine();
        input.nextLine();

    }

    public static void checkbalance(){
        System.out.println("your Account balance is:" + balance);
    }
    public static void deposite(){
        Scanner amount = new Scanner(System.in);
        System.out.println("Enter amount to deposit: ");
        double amount1 = amount.nextDouble();
        if(amount1 > 0){
            balance += amount1;
            System.out.println("Successfully deposited: " + "$"+amount1);
            System.out.println("New balance: " + "$"+balance);
        }else {
            System.out.println("enter a positive amount please");
        }
    }

    public static void withdraw(){
        Scanner amount = new Scanner(System.in);
        System.out.println("Enter amount to deposit: ");
        double amount1 = amount.nextDouble();
        if(amount1 > 0){
            if(amount1 <= balance){

                balance -= amount1;
                System.out.println("Successfully deposited: " + "$"+amount1);
                System.out.println("New balance: " + "$"+balance);
            }else {
                System.out.println("Insufficient balance try to fund your account");

            }
        }else {
            System.out.println("Invalid amount! Please enter a positive number.");
        }
    }

}
