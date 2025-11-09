import java.sql.SQLOutput;
import java.util.Scanner;


public class Main {
   static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        //BANKING PROGRAM

        //DECLARE VARIABLES

        double balance = 0;
        boolean isRunnig = true;
        int choice;



        while (isRunnig) {
            //DISPLAY MENU
            System.out.println("**********************");
            System.out.println("BANKING PROGRAME");
            System.out.println("**********************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("**********************");

            //GET AND PROCESS USERS CHOICE

            System.out.printf("Enter your choice(1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunnig = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }
        //EXIT MESSAGE
        System.out.println("***************************");
        System.out.println("Thank you! Have a nice day!");
        System.out.println("***************************");

        scanner.close();
    }

    //showBalance()

    static void showBalance(double balance) {
        System.out.println("**********************");
        System.out.printf("$%.2f\n",balance);
    }

    //deposit()
    static double deposit() {
        double amount;
        System.out.printf("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount < 0) {
            System.out.println("Amount can't be negative");
            return 0;
        }
        else{
            return amount;
        }

    }

    //withdraw()
    static double withdraw(double balance) {
        double amount;
        System.out.printf("Enter an amount to be withdrawn: ");
        amount = scanner.nextDouble();

        if(amount > balance) {
            System.out.println("Insufficient funds");
            return 0;
        }
        else if(amount < 0) {
            System.out.println("Amount can't be negative");
            return 0;
        }
        else {
            return amount;
        }

    }
}