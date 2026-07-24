import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // Store menu names
    static String[] menuNames = {
            // Coffee
            "Americano",
            "Latte",
            "Cappuccino",

            // Tea
            "Green Tea",
            "Thai Tea",
            "Matcha Latte",

            // Non-Coffee
            "Cocoa",
            "Chocolate",
            "Strawberry Milk",

            // Bakery
            "Croissant",
            "Brownie",
            "Cookie"
    };

    // Store menu prices
    static double[] menuPrices = {
            // Coffee
            50, 60, 65,

            // Tea
            55, 50, 65,

            // Non-Coffee
            55, 60, 50,

            // Bakery
            65, 60, 40
    };


    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("       COFFEE SHOP SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Show Menu");
            System.out.println("2. Order Product");
            System.out.println("0. Exit");

            System.out.println("---------------------------------");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();


            switch (choice) {

                case 1:
                    showMenu();
                    break;

                case 2:
                    orderProduct();
                    break;

                case 0:
                    System.out.println(
                            "\nThank you for using Coffee Shop System!"
                    );
                    break;

                default:
                    System.out.println(
                            "\nInvalid choice. Please try again."
                    );
            }

        } while (choice != 0);

        scanner.close();
    }


    // ==============================
    // SHOW MENU
    // ==============================

    public static void showMenu() {

        System.out.println("\n============== MENU ==============");


        // Coffee
        System.out.println("\n---------- COFFEE ----------");

        for (int i = 0; i < 3; i++) {

            printMenuItem(i);
        }


        // Tea
        System.out.println("\n------------ TEA ------------");

        for (int i = 3; i < 6; i++) {

            printMenuItem(i);
        }


        // Non-Coffee
        System.out.println("\n--------- NON-COFFEE ---------");

        for (int i = 6; i < 9; i++) {

            printMenuItem(i);
        }


        // Bakery
        System.out.println("\n----------- BAKERY -----------");

        for (int i = 9; i < menuNames.length; i++) {

            printMenuItem(i);
        }


        System.out.println("\n=================================");
    }


    // Display menu item
    public static void printMenuItem(int index) {

        System.out.printf(
                "%2d. %-20s %6.2f THB%n",
                index + 1,
                menuNames[index],
                menuPrices[index]
        );
    }


    // ==============================
    // ORDER PRODUCT
    // ==============================

    public static void orderProduct() {

        showMenu();


        System.out.print(
                "\nEnter product number: "
        );

        int productNumber =
                scanner.nextInt();


        // Check product number
        if (productNumber < 1 ||
                productNumber > menuNames.length) {

            System.out.println(
                    "Product not found."
            );

            return;
        }


        System.out.print(
                "Enter quantity: "
        );

        int quantity =
                scanner.nextInt();


        // Check quantity
        if (quantity <= 0) {

            System.out.println(
                    "Quantity must be greater than 0."
            );

            return;
        }


        double total =
                menuPrices[productNumber - 1]
                        * quantity;


        System.out.println(
                "\n========== ORDER SUMMARY =========="
        );

        System.out.println(
                "Product: "
                        + menuNames[productNumber - 1]
        );

        System.out.println(
                "Quantity: "
                        + quantity
        );

        System.out.printf(
                "Price: %.2f THB%n",
                menuPrices[productNumber - 1]
        );

        System.out.printf(
                "Total: %.2f THB%n",
                total
        );

        System.out.println(
                "Order placed successfully!"
        );

        System.out.println(
                "==================================="
        );
    }
}
