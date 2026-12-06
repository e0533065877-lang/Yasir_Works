import java.util.Scanner;

public class BankingProject {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0;
        boolean isRunnning = true;
        int choice;

        while (isRunnning) {
            System.out.println("***************");
            System.out.println("Banking Program");
            System.out.println("***************");
            System.out.println("1. Show balance");
            System.out.println("2. Show Deposite");
            System.out.println("3. Show Withdraw");
            System.out.println("4. Exsit ");
            System.out.print("Enter your choice from 1-4");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    showBalance(balance);

                    break;
                case 2:
                    balance = balance + deposite();

                    break;
                case 3:
                balance -= Withdraw(balance);
                    break;
                case 4:
                    System.out.println("Exist");

                    break;
                case 5:
                    isRunnning = false;

                default:
                    System.out.println("Invalid choice");
                    break;
            }

        }

        scanner.close();
    }

    static void showBalance(double balance) {
        System.out.printf("$%.2f\n", balance);

    }

    static double deposite() {
        double amount;
        System.out.println("Enter an amount to be diopsited");
        amount = scanner.nextDouble();
        if (amount < 0) {
            System.out.println("Amount cant be negeitave");
            return 0;

        } else {

            return amount;
        }

    }
static double Withdraw(double balance) {

        double amount;
        System.out.println("Enter amount to be withdrawn");
        amount = scanner.nextDouble();
        if (amount > balance) {
            System.out.println("insufficent funs");
            return 0; // أضف هذا السطر
        } else if (amount < 0) {
            System.out.println("amount cant be negitive");
            return 0; // أضف هذا السطر
        } else {
            return amount;
        }
    }
}