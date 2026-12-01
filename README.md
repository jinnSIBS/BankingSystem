# BankingSystem

 Review the Existing Code


import java.util.Scanner;

public class BankingSystem {

    static String accountName = "John";
    static double balance = 1000;

    public static void deposit(double a) {

        balance = balance + a;

        System.out.println("Deposit successful!");
        System.out.println("New Balance: " + balance);
    }

    public static void withdraw(double a) {

        if (a <= balance) {

            balance = balance - a;

            System.out.println("Withdrawal successful!");
            System.out.println("New Balance: " + balance);

        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void display() {

        System.out.println("Account Name: " + accountName);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                display();

            } else if (choice == 2) {

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                deposit(amount);

            } else if (choice == 3) {

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                withdraw(amount);

            } else if (choice == 4) {

                System.out.println("Thank you for banking!");

            } else {

                System.out.println("Invalid choice.");
            }

        } while (choice != 4);

    }
}


Task

Review the code and identify at least 10 issues.

Use the following guide:

Category

What to examine

Naming conventions

Variables and methods

Code formatting

Indentation and organization

Logical errors

Incorrect transaction behavior

Input validation

Invalid deposit and withdrawal amounts

Exception handling

Unexpected user input

Encapsulation

Access to account information

Security

Protection of sensitive account data

Maintainability

Reusability and code organization

Software reliability

Preventing invalid account states

Testing

Missing test cases

Students must document their findings before making corrections.

Part C – Submit Code Review Findings

The reviewer should create a file named:

CODE_REVIEW.md

The reviewer should document at least 10 findings.

Part D – Commit and Push Changes

Part E – Conduct the Technical Code Review
The reviewer must:
1. Examine the changes in the Files Changed tab.
2. Check whether the original problems were corrected.
3. Leave comments on problematic lines.
4. Identify any new issues introduced by the modifications.
5. Check whether existing functionality still works.
6. Approve the changes or request modifications.

Possible review outcomes:

Comment: General feedback or suggestion.

Request changes: Corrections are required.

Approve: The changes meet the requirements.

 

Part F – Apply Corrections and Perform Regression Testing

If the reviewer requests changes, the original developer must:

Read the review comments.

Modify the source code.

Commit the corrections.

Push the updated branch.

Ask the reviewer to inspect the changes again.
