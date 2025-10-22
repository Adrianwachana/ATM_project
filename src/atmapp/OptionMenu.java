package atmapp;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OptionMenu extends Account {
    Scanner menuInput = new Scanner(System.in);
    DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");

    HashMap<Integer, Integer> data = new HashMap<Integer, Integer>();
    int selection;

    public void getLogin() throws IOException {
        int x = 1; // loop control variable

        do {
            try {
                // Adding dummy data for testing (customerNumber, pin)
                data.put(667, 57);
                data.put(668, 58);

                System.out.println("Welcome to the ATM project");

                System.out.println("Enter your customer Number:");
                setCustomerNumber(menuInput.nextInt());

                System.out.println("Enter your PIN:");
                setPinNumber(menuInput.nextInt());

            } catch (Exception e) {
                System.out.println("\nWrong customer Number or pin number\n");
                x = 2;
            }

            // Loop through map entries to check login
            for (Map.Entry<Integer, Integer> entry : data.entrySet()) {
                if (entry.getKey() == getCustomerNumber() && entry.getValue() == getPinNumber()) {
                    getAccountType();
                }
            }

        } while (x == 1);

        System.out.println("\nWrong customer Number or pin number\n");
    }

    public void getAccountType() {
        System.out.println("Select the account you want to access:");
        System.out.println("Type 1 - Checking Account");
        System.out.println("Type 2 - Saving Account");
        System.out.println("Type 3 - Exit");
        System.out.println("Choice:");

        selection = menuInput.nextInt();

        switch (selection) {
            case 1:
                getChecking();
                break;
            case 2:
                getSaving();
                break;
            case 3:
                System.out.println("Thank you for using this ATM, bye");
                break;
            default:
                System.out.println("\nInvalid Choice.\n");
                getAccountType();
        }
    }

    // Dummy placeholder methods so code compiles — actual logic goes in Account.java
    public void getChecking() {
        System.out.println("Accessing Checking Account...");
    }

    public void getSaving() {
        System.out.println("Accessing Saving Account...");
    }
}
