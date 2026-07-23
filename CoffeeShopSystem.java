import java.util.Scanner;

public class CoffeeShopSystem {

    static Scanner scanner = new Scanner(System.in);

    // ==============================
    // MENU DATA
    // ==============================

    // Menu categories
    static String[] categories = {
            "Coffee",
            "Tea",
            "Non-Coffee",
            "Soda",
            "Bakery"
    };

    // Menu names
    static String[] menuNames = {

            // Coffee
            "Americano",
            "Espresso",
            "Latte",
            "Cappuccino",
            "Mocha",
            "Caramel Macchiato",
            "Vanilla Latte",
            "Hazelnut Latte",

            // Tea
            "Green Tea",
            "Thai Tea",
            "Black Tea",
            "Lemon Tea",
            "Matcha Latte",
            "Matcha Strawberry",

            // Non-Coffee
            "Chocolate",
            "Cocoa",
            "Strawberry Milk",
            "Caramel Milk",
            "Milk Tea",

            // Soda
            "Lemon Soda",
            "Strawberry Soda",
            "Blue Hawaii Soda",
            "Passion Fruit Soda",

            // Bakery
            "Croissant",
            "Chocolate Cake",
            "Cheesecake",
            "Brownie",
            "Cookie",
            "Blueberry Muffin"
    };

    // Menu prices
    static double[] menuPrices = {

            // Coffee
            50, 45, 60, 65, 70, 75, 70, 70,

            // Tea
            55, 50, 45, 50, 65, 75,

            // Non-Coffee
            60, 55, 50, 55, 60,

            // Soda
            50, 55, 55, 60,

            // Bakery
            65, 80, 85, 60, 40, 55
    };

    // Order quantities
    static int[] orderQuantity =
            new int[menuNames.length];


    // ==============================
    // MAIN METHOD
    // ==============================

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("          AAMONZE CAFE           ");
            System.out.println("=================================");

            System.out.println("1. Show Menu");
            System.out.println("2. Order Product");
            System.out.println("3. Show Order");
            System.out.println("4. Edit Order");
            System.out.println("5. Delete Order");
            System.out.println("6. Payment");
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

                case 3:
                    showOrder();
                    break;

                case 4:
                    editOrder();
                    break;

                case 5:
                    deleteOrder();
                    break;

                case 6:
                    payment();
                    break;

                case 0:
                    System.out.println(
                            "\nThank you for using AAMONZE Cafe!"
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

        for (int i = 0; i < 8; i++) {

            printMenuItem(i);
        }


        // Tea
        System.out.println("\n------------ TEA ------------");

        for (int i = 8; i < 14; i++) {

            printMenuItem(i);
        }


        // Non-Coffee
        System.out.println("\n--------- NON-COFFEE ---------");

        for (int i = 14; i < 19; i++) {

            printMenuItem(i);
        }


        // Soda
        System.out.println("\n------------ SODA ------------");

        for (int i = 19; i < 23; i++) {

            printMenuItem(i);
        }


        // Bakery
        System.out.println("\n----------- BAKERY -----------");

        for (int i = 23; i < menuNames.length; i++) {

            printMenuItem(i);
        }


        System.out.println("\n=================================");
    }


    // ==============================
    // PRINT MENU ITEM
    // ==============================

    public static void printMenuItem(int index) {

        System.out.printf(
                "%2d. %-25s %6.2f THB%n",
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


        if (quantity <= 0) {

            System.out.println(
                    "Quantity must be greater than 0."
            );

            return;
        }


        // Add quantity to order
        orderQuantity[productNumber - 1]
                += quantity;


        System.out.println(
                "\n" +
                        menuNames[productNumber - 1] +
                        " x " +
                        quantity +
                        " has been added to your order."
        );
    }


    // ==============================
    // SHOW ORDER
    // ==============================

    public static void showOrder() {

        double total = 0;

        boolean hasOrder = false;


        System.out.println(
                "\n=========== ORDER LIST ==========="
        );


        for (int i = 0;
             i < orderQuantity.length;
             i++) {


            if (orderQuantity[i] > 0) {

                double subtotal =
                        menuPrices[i]
                                * orderQuantity[i];


                System.out.printf(
                        "%2d. %-25s x %2d = %8.2f THB%n",

                        i + 1,

                        menuNames[i],

                        orderQuantity[i],

                        subtotal
                );


                total += subtotal;

                hasOrder = true;
            }
        }


        if (!hasOrder) {

            System.out.println(
                    "Your order is empty."
            );

        } else {

            System.out.println(
                    "---------------------------------"
            );


            System.out.printf(
                    "Total: %.2f THB%n",
                    total
            );
        }
    }


    // ==============================
    // EDIT ORDER
    // ==============================

    public static void editOrder() {


        // Show current order
        showOrder();


        System.out.print(
                "\nEnter product number to edit: "
        );

        int productNumber =
                scanner.nextInt();


        if (productNumber < 1 ||
                productNumber > menuNames.length) {

            System.out.println(
                    "Product not found."
            );

            return;
        }


        // Check whether product exists in order
        if (orderQuantity[productNumber - 1]
                == 0) {

            System.out.println(
                    "This product is not in your order."
            );

            return;
        }


        System.out.print(
                "Enter new quantity: "
        );

        int newQuantity =
                scanner.nextInt();


        if (newQuantity <= 0) {

            System.out.println(
                    "Quantity must be greater than 0."
            );

            return;
        }


        // Update quantity
        orderQuantity[productNumber - 1]
                = newQuantity;


        System.out.println(
                "\nOrder updated successfully."
        );
    }


    // ==============================
    // DELETE ORDER
    // ==============================

    public static void deleteOrder() {


        // Show current order
        showOrder();


        System.out.print(
                "\nEnter product number to delete: "
        );

        int productNumber =
                scanner.nextInt();


        if (productNumber < 1 ||
                productNumber > menuNames.length) {

            System.out.println(
                    "Product not found."
            );

            return;
        }


        // Check whether product exists in order
        if (orderQuantity[productNumber - 1]
                == 0) {

            System.out.println(
                    "This product is not in your order."
            );

            return;
        }


        // Delete product
        orderQuantity[productNumber - 1]
                = 0;


        System.out.println(
                "\nProduct removed successfully."
        );
    }


    // ==============================
    // PAYMENT
    // ==============================

    public static void payment() {

        double total = 0;


        // Calculate total price
        for (int i = 0;
             i < orderQuantity.length;
             i++) {

            total +=
                    menuPrices[i]
                            * orderQuantity[i];
        }


        // Check empty order
        if (total == 0) {

            System.out.println(
                    "\nYour order is empty."
            );

            return;
        }


        // Show order
        showOrder();


        System.out.print(
                "\nEnter payment amount: "
        );

        double money =
                scanner.nextDouble();


        // Check payment
        if (money < total) {

            System.out.println(
                    "\nInsufficient payment."
            );

        } else {

            double change =
                    money - total;


            System.out.println(
                    "\n========== PAYMENT =========="
            );


            System.out.printf(
                    "Total: %.2f THB%n",
                    total
            );


            System.out.printf(
                    "Paid: %.2f THB%n",
                    money
            );


            System.out.printf(
                    "Change: %.2f THB%n",
                    change
            );


            System.out.println(
                    "Payment successful!"
            );


            System.out.println(
                    "============================="
            );


            // Clear order after payment
            for (int i = 0;
                 i < orderQuantity.length;
                 i++) {

                orderQuantity[i] = 0;
            }
        }
    }
}
