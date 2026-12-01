import java.math.BigDecimal;
import java.util.Scanner;


//console interface for interacting with an Account.

public class BankingSystem {

    private static final int MENU_DISPLAY = 1;
    private static final int MENU_DEPOSIT = 2;
    private static final int MENU_WITHDRAW = 3;
    private static final int MENU_HISTORY = 4;
    private static final int MENU_EXIT = 5;

    private static final int ACTION_BACK_TO_MENU = 1;
    private static final int ACTION_EXIT = 2;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Account account = createAccount(scanner);
            if (account == null || !login(scanner, account)) {
                return;
            }
            runMenu(scanner, account);
        }
    }

    private static Account createAccount(Scanner scanner) {
        while (true) {
            System.out.print("Enter account name: ");
            if (!scanner.hasNextLine()) return null;
            String name = scanner.nextLine();

            System.out.print("Create a 4-digit PIN: ");
            if (!scanner.hasNextLine()) return null;
            String pin = scanner.nextLine().trim();

            BigDecimal initialBalance = readAmount(scanner, "Enter starting balance: ");
            if (initialBalance == null) return null;

            try {
                return new Account(name, pin, initialBalance);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Try again.\n");
            }
        }
    }

    private static boolean login(Scanner scanner, Account account) {
        for (int attempts = 1; attempts <= 3; attempts++) {
            System.out.print("Enter PIN to log in: ");
            if (!scanner.hasNextLine()) return false;

            if (account.checkPin(scanner.nextLine().trim())) {
                return true;
            }
            System.out.println("Wrong PIN (" + attempts + "/3).");
        }
        System.out.println("Too many failed attempts. Exiting.");
        return false;
    }

    private static void runMenu(Scanner scanner, Account account) {
        boolean running = true;

        while (running) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (!scanner.hasNextLine()) {
                System.out.println("\nInput closed. Goodbye!");
                break;
            }

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            switch (choice) {
                case MENU_DISPLAY -> {
                    displayAccount(account);
                    running = promptNextAction(scanner);
                }
                case MENU_DEPOSIT -> {
                    handleDeposit(scanner, account);
                    running = promptNextAction(scanner);
                }
                case MENU_WITHDRAW -> {
                    handleWithdraw(scanner, account);
                    running = promptNextAction(scanner);
                }
                case MENU_HISTORY -> {
                    account.getHistory().forEach(System.out::println);
                    running = promptNextAction(scanner);
                }
                case MENU_EXIT -> {
                    System.out.println("Thank you for banking!");
                    running = false;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }


    //asks the user whether to return to the main menu or exit after a feature finishes
    private static boolean promptNextAction(Scanner scanner) {
        while (true) {
            System.out.println("\nWhat would you like to do next?");
            System.out.println("1. Back to Menu");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            if (!scanner.hasNextLine()) {
                System.out.println("\nInput closed. Thank you for banking!");
                return false;
            }

            try {
                int nextChoice = Integer.parseInt(scanner.nextLine().trim());
                if (nextChoice == ACTION_BACK_TO_MENU) {
                    return true;
                }
                if (nextChoice == ACTION_EXIT) {
                    System.out.println("Thank you for banking!");
                    return false;
                }
                System.out.println("Invalid choice. Please enter 1 or 2.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        }
    }

    private static void displayAccount(Account account) {
        System.out.println("Account Name: " + account.getAccountName());
        System.out.println("Balance: " + account.getBalance());
    }

    private static void handleDeposit(Scanner scanner, Account account) {
        BigDecimal amount = readAmount(scanner, "Enter deposit amount: ");
        if (amount == null) return;

        try {
            account.deposit(amount);
            System.out.println("Deposit successful! New Balance: " + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleWithdraw(Scanner scanner, Account account) {
        BigDecimal amount = readAmount(scanner, "Enter withdrawal amount: ");
        if (amount == null) return;

        try {
            account.withdraw(amount);
            System.out.println("Withdrawal successful! New Balance: " + account.getBalance());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }


    //safely parses a finite numeric amount without leaving bad tokens in the Scanner
    private static BigDecimal readAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return null;

        String input = scanner.nextLine().trim();
        try {
            double check = Double.parseDouble(input);
            if (Double.isNaN(check) || Double.isInfinite(check)) {
                System.out.println("Invalid amount: NaN and Infinity are not allowed.");
                return null;
            }
            return new BigDecimal(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount: please enter a valid number.");
            return null;
        }
    }
}