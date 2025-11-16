

import java.util.Scanner;


abstract class Account {

    private String accNumber;     
    private String holderName;
    protected double balance;

    public Account(String accNumber, String holderName, double balance) {
        this.accNumber = accNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Abstract method (must be overridden)
    public abstract void calculateInterest();

    // Encapsulated getters
    public String getAccNumber() {
        return accNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    // Method Overloading (compile-time polymorphism)
    public void deposit(double amt) {
        if (amt > 0) {
            balance += amt;
            System.out.println("Deposited: " + amt);
        }
    }

    public void deposit(double amt, String msg) {
        balance += amt;
        System.out.println(msg + amt);
    }

    // Normal withdraw method (can be overridden if needed)
    public void withdraw(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid amount");
        } else if (amt > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amt;
            System.out.println("Withdrawn: " + amt);
        }
    }

    public void showBasicDetails() {
        System.out.println("\nAccount No   : " + accNumber);
        System.out.println("Holder Name  : " + holderName);
        System.out.println("Balance      : " + balance);
    }
}

// ---------- INHERITANCE ----------
class SavingsAccount extends Account {

    public SavingsAccount(String accNumber, String holderName, double balance) {
        super(accNumber, holderName, balance);
    }

    // METHOD OVERRIDING (runtime polymorphism)
    @Override
    public void calculateInterest() {
        double interest = balance * 0.03;  // 3% interest
        System.out.println("Savings Interest Added: " + interest);
        balance += interest;
    }

    // Overriding withdraw to have a limit
    @Override
    public void withdraw(double amt) {
        if (amt > balance - 500) {   // minimum balance = 500
            System.out.println("Cannot withdraw. Maintain minimum balance of 500.");
        } else {
            super.withdraw(amt); // calling parent version
        }
    }
}

// Another class to show polymorphism & dynamic dispatch
class CurrentAccount extends Account {

    public CurrentAccount(String accNumber, String holderName, double balance) {
        super(accNumber, holderName, balance);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Current accounts do not get interest.");
    }
}

// ---------- MAIN CLASS ----------
public class BankMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Runtime Polymorphism (Dynamic Dispatch)
        Account acc;

        System.out.println("Choose Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        int ch = sc.nextInt();

        if (ch == 1) {
            acc = new SavingsAccount("SA1001", "Rohit Mishra", 6000);
        } else {
            acc = new CurrentAccount("CA2001", "Amrita Mishra", 8000);
        }

        int option;
        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Details");
            System.out.println("4. Add Interest");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Amount: ");
                    double d = sc.nextDouble();
                    acc.deposit(d); // dynamic method binding
                    break;

                case 2:
                    System.out.print("Amount: ");
                    double w = sc.nextDouble();
                    acc.withdraw(w); // overridden method used based on object type
                    break;

                case 3:
                    acc.showBasicDetails();
                    break;

                case 4:
                    acc.calculateInterest(); // polymorphic call
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (option != 5);

        sc.close();
    }
}
