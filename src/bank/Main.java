
package bank;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static BankQueue bank = new BankQueue();

    static ReportManager report = new ReportManager(bank);

    // Read integer safely
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                int n = Integer.parseInt(sc.nextLine());

                return n;
            }
            catch (NumberFormatException e) {
                System.out.println("Please Enter a Valid Number!");
            }
        }
    }

    // Generate customer token
    public static void generateToken() {

        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name Cannot Be Empty!");
            return;
        }

        int age = readInt("Enter Customer Age: ");

        if (age < 0 || age > 120) {
            System.out.println("Invalid Age!");
            return;
        }

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.println("\nIs Customer a Person with Disability?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        int disabilityChoice = readInt("Enter Choice: ");

        if (disabilityChoice != 1 && disabilityChoice != 2) {
            System.out.println("Invalid Choice!");
            return;
        }

        boolean disability = (disabilityChoice == 1);

        System.out.println("\n--- SELECT BANK SERVICE ---");
        System.out.println("1. Cash Deposit");
        System.out.println("2. Cash Withdrawal");
        System.out.println("3. Account Opening");
        System.out.println("4. Money Transfer");
        System.out.println("5. Passbook Update");
        System.out.println("6. Other Services");

        int serviceChoice = readInt("Enter Service Choice: ");

        String service;

        switch (serviceChoice) {

            case 1:
                service = "Cash Deposit";
                break;

            case 2:
                service = "Cash Withdrawal";
                break;

            case 3:
                service = "Account Opening";
                break;

            case 4:
                service = "Money Transfer";
                break;

            case 5:
                service = "Passbook Update";
                break;

            case 6:
                service = "Other Services";
                break;

            default:
                System.out.println("Invalid Service Choice!");
                return;
        }

        bank.addCustomer(name, age, phone, service, disability);
    }

    // Main menu
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n");
            System.out.println("==========================================");
            System.out.println("       BANK TOKEN MANAGEMENT SYSTEM");
            System.out.println("==========================================");

            System.out.println("1. Generate New Token");
            System.out.println("2. Display All Waiting Customers");
            System.out.println("3. Display Priority Customers");
            System.out.println("4. Display Normal Customers");
            System.out.println("5. Serve Next Customer");
            System.out.println("6. Complete Customer Service");
            System.out.println("7. Search Customer By Token");
            System.out.println("8. Display Served Customers");
            System.out.println("9. Display Bank Counter Status");
            System.out.println("10. Daily Customer Report");
            System.out.println("11. Exit");

            System.out.println("==========================================");

            choice = readInt("Enter Your Choice: ");

            switch (choice) {

                case 1:
                    generateToken();
                    break;

                case 2:
                    bank.displayAllWaiting();
                    break;

                case 3:
                    bank.displayPriorityQueue();
                    break;

                case 4:
                    bank.displayNormalQueue();
                    break;

                case 5:
                    bank.serveCustomer();
                    break;

                case 6:
                    int counter = readInt(
                        "Enter Counter Number (1-3): "
                    );

                    bank.completeService(counter);
                    break;

                case 7:
                    int token = readInt(
                        "Enter Token Number to Search: "
                    );

                    bank.searchCustomer(token);
                    break;

                case 8:
                    bank.displayServedCustomers();
                    break;

                case 9:
                    bank.displayCounters();
                    break;

                case 10:
                    report.showReport();
                    break;

                case 11:
                    System.out.println(
                        "\nThank You For Using Bank Token Management System!"
                    );
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 11);

        sc.close();
    }
}
