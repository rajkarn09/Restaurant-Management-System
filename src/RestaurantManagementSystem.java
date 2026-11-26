import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class RestaurantManagementSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        List<Order> orders = new ArrayList<>();

        System.out.println("Welcome to the Restaurant Management System.");
        System.out.println("Follow the on-screen instructions to use the application.");

        while (true) {
            System.out.println("\n=== RESTAURANT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add a food item to the menu");
            System.out.println("2. View available food items and prices");
            System.out.println("3. Create a NEW customer order");
            System.out.println("4. Calculate total bill for an existing order");
            System.out.println("5. Update an existing order's status");
            System.out.println("6. Display previous orders");
            System.out.println("0. Exit the application");
            System.out.print("Enter your choice (0-6): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addFoodItem(scanner, menu);
                    break;

                case "2":
                    showMenu(menu);
                    break;

                case "3":
                    createOrder(scanner, menu, orders);
                    break;

                case "4":
                    calculateBill(scanner, orders);
                    break;

                case "5":
                    updateOrderStatus(scanner, orders);
                    break;

                case "6":
                    displayPreviousOrders(orders);
                    break;

                case "0":
                    System.out.println("Application closed.");
                    scanner.close();
                    return;

                default:
                    System.out.println(
                        "Invalid choice. Please enter a number from 0 to 6."
                    );
            }
        }
    }

    private static void addFoodItem(Scanner scanner, Menu menu) {
        System.out.println("\n--- ADD FOOD ITEM ---");

        System.out.print("Enter food item name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter food item price (EUR): ");
        String input = scanner.nextLine().trim();

        try {
            BigDecimal price = new BigDecimal(input);
            MenuItem item = new MenuItem(name, price);
            menu.addItem(item);

            System.out.printf(
                "Added: %s - EUR %.2f%n",
                item.getName(),
                item.getPrice()
            );

            System.out.println(
                "Select option 1 again to add another food item."
            );

        } catch (IllegalArgumentException ex) {
            System.out.println("Item not added: " + ex.getMessage());
            System.out.println(
                "Select option 1 to try again."
            );
        }
    }

    private static void showMenu(Menu menu) {
        System.out.println("\n--- AVAILABLE FOOD ITEMS ---");

        if (menu.getItems().isEmpty()) {
            System.out.println("No food items are available.");
            System.out.println(
                "Select option 1 to add your first food item."
            );
            return;
        }

        printFoodItems(menu);

        System.out.println(
            "Select another option from the main menu to continue."
        );
    }

    private static void printFoodItems(Menu menu) {
        List<MenuItem> items = menu.getItems();

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);

            System.out.printf(
                "%d. %s - EUR %.2f%n",
                i + 1,
                item.getName(),
                item.getPrice()
            );
        }
    }

    private static void createOrder(
            Scanner scanner,
            Menu menu,
            List<Order> orders) {

        System.out.println("\n--- CREATE CUSTOMER ORDER ---");

        if (menu.getItems().isEmpty()) {
            System.out.println("Cannot create an order.");
            System.out.println(
                "The menu is empty. Add food items using option 1 first."
            );
            return;
        }

        Order order = new Order(orders.size() + 1);

        System.out.println(
            "Starting NEW Order #" + order.getOrderNumber() + "."
        );

        if (!orders.isEmpty()) {
            System.out.println(
                "Previously saved orders will not be changed."
            );
        }

        System.out.println("\nHOW TO CREATE AN ORDER:");
        System.out.println("Step 1: Choose a food item using its number.");
        System.out.println("Step 2: Enter the quantity you want to order.");
        System.out.println("Step 3: Repeat to add more food items.");
        System.out.println(
            "Step 4: Enter 0 to finish (requires at least one item)."
        );

        while (true) {
            System.out.println("\n--- SELECT FOOD ITEM ---");
            printFoodItems(menu);

            System.out.println(
                "0. Finish order / return to menu if empty"
            );

            System.out.print(
                "Enter the number of the food item you want: "
            );

            String input = scanner.nextLine().trim();
            int itemNumber;

            try {
                itemNumber = Integer.parseInt(input);

            } catch (NumberFormatException ex) {
                System.out.println(
                    "Invalid input. Please enter a number from the list."
                );
                continue;
            }

            if (itemNumber == 0) {

                if (order.isEmpty()) {
                    System.out.println(
                        "No new order was saved because no food items were selected."
                    );

                    if (!orders.isEmpty()) {
                        System.out.println(
                            "Previously saved orders remain unchanged " +
                            "(including Order #" +
                            orders.get(orders.size() - 1)
                                  .getOrderNumber() + ")."
                        );
                    }

                    System.out.println("Returning to the main menu.");
                    return;
                }

                orders.add(order);

                System.out.println("\n=================================");
                System.out.println("ORDER CREATED SUCCESSFULLY");
                System.out.println("=================================");

                System.out.println(
                    "Order Number: #" + order.getOrderNumber()
                );

                System.out.println("\n--- ORDER DETAILS ---");

                for (Map.Entry<MenuItem, Integer> entry
                        : order.getItems().entrySet()) {

                    System.out.printf(
                        "%s x%d%n",
                        entry.getKey().getName(),
                        entry.getValue()
                    );
                }

                System.out.println(
                    "\nOrder saved in this session. " +
                    "Select 3 only to start another NEW order."
                );

                return;
            }

            if (itemNumber < 1
                    || itemNumber > menu.getItems().size()) {

                System.out.println(
                    "Invalid selection. Choose a number shown in the menu."
                );
                continue;
            }

            MenuItem selected = menu.getItems().get(itemNumber - 1);

            System.out.println(
                "\nSelected food item: " + selected.getName()
            );

            System.out.print(
                "Enter quantity (whole number greater than 0): "
            );

            String quantityInput = scanner.nextLine().trim();

            try {
                int quantity = Integer.parseInt(quantityInput);

                order.addItem(selected, quantity);

                System.out.println(
                    "Added " + quantity + " x "
                    + selected.getName() + " to the order."
                );

                System.out.println(
                    "Choose another food item, or enter 0 to save."
                );

            } catch (NumberFormatException ex) {
                System.out.println(
                    "Invalid quantity. Please enter a whole number."
                );

            } catch (IllegalArgumentException ex) {
                System.out.println(
                    "Item not added: " + ex.getMessage()
                );
            }
        }
    }

    private static void calculateBill(
            Scanner scanner,
            List<Order> orders) {

        System.out.println("\n--- CALCULATE TOTAL BILL ---");

        if (orders.isEmpty()) {
            System.out.println("No completed orders are available.");
            System.out.println(
                "Select option 3 to create an order first."
            );
            return;
        }

        System.out.println("Available orders:");

        for (Order order : orders) {
            System.out.println(
                "Order #" + order.getOrderNumber()
            );
        }

        System.out.print(
            "Enter the order number to calculate (0 to return): "
        );

        String input = scanner.nextLine().trim();
        int number;

        try {
            number = Integer.parseInt(input);

        } catch (NumberFormatException ex) {
            System.out.println(
                "Invalid order number. Enter a number shown above."
            );
            return;
        }

        if (number == 0) {
            System.out.println("Returning to the main menu.");
            return;
        }

        Order selectedOrder = null;

        for (Order order : orders) {
            if (order.getOrderNumber() == number) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println(
                "Order #" + number + " was not found."
            );
            return;
        }

        System.out.println(
            "\n--- BILL FOR ORDER #" + number + " ---"
        );

        System.out.printf(
            "%-22s %5s %12s %12s%n",
            "Food item",
            "Qty",
            "Unit (EUR)",
            "Amount (EUR)"
        );

        for (Map.Entry<MenuItem, Integer> entry
                : selectedOrder.getItems().entrySet()) {

            MenuItem item = entry.getKey();
            int quantity = entry.getValue();

            BigDecimal lineTotal = item.getPrice()
                .multiply(BigDecimal.valueOf(quantity));

            System.out.printf(
                "%-22s %5d %12.2f %12.2f%n",
                item.getName(),
                quantity,
                item.getPrice(),
                lineTotal
            );
        }

        System.out.println(
            "-----------------------------------------------------"
        );

        System.out.printf(
            "TOTAL BILL: EUR %.2f%n",
            selectedOrder.calculateTotal()
        );

        System.out.println(
            "Bill calculated successfully. Order remains saved."
        );
    }

    private static void updateOrderStatus(
            Scanner scanner,
            List<Order> orders) {

        System.out.println("\n--- UPDATE ORDER STATUS ---");

        if (orders.isEmpty()) {
            System.out.println("No saved orders are available.");
            System.out.println(
                "Select option 3 to create an order first."
            );
            return;
        }

        System.out.println(
            "Available orders and current statuses:"
        );

        for (Order order : orders) {
            System.out.println(
                "Order #" + order.getOrderNumber() +
                " - " + order.getStatus()
            );
        }

        System.out.print(
            "Enter the order number to update (0 to return): "
        );

        String orderInput = scanner.nextLine().trim();
        int orderNumber;

        try {
            orderNumber = Integer.parseInt(orderInput);

        } catch (NumberFormatException ex) {
            System.out.println(
                "Invalid order number. Enter a number shown above."
            );
            return;
        }

        if (orderNumber == 0) {
            System.out.println("Returning to the main menu.");
            return;
        }

        Order selectedOrder = null;

        for (Order order : orders) {
            if (order.getOrderNumber() == orderNumber) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println(
                "Order #" + orderNumber + " was not found."
            );
            return;
        }

        System.out.println(
            "Current status for Order #" + orderNumber +
            ": " + selectedOrder.getStatus()
        );

        System.out.println("Choose the new status:");

        Order.Status[] statuses = Order.Status.values();

        for (int i = 0; i < statuses.length; i++) {
            System.out.println(
                (i + 1) + ". " + statuses[i]
            );
        }

        System.out.println("0. Return without updating");

        System.out.print(
            "Enter the new status number (0-4): "
        );

        int choice;

        try {
            choice = Integer.parseInt(
                scanner.nextLine().trim()
            );

        } catch (NumberFormatException ex) {
            System.out.println(
                "Invalid input. Order status was not changed."
            );
            return;
        }

        if (choice == 0) {
            System.out.println("Order status was not changed.");
            return;
        }

        if (choice < 1 || choice > statuses.length) {
            System.out.println(
                "Invalid status number. Order status was not changed."
            );
            return;
        }

        Order.Status oldStatus = selectedOrder.getStatus();
        Order.Status newStatus = statuses[choice - 1];

        if (oldStatus == newStatus) {
            System.out.println(
                "Order #" + orderNumber + " is already " +
                newStatus + ". No change was necessary."
            );
            return;
        }

        selectedOrder.updateStatus(newStatus);

        System.out.println(
            "\nORDER STATUS UPDATED SUCCESSFULLY"
        );

        System.out.println(
            "Order Number: #" + selectedOrder.getOrderNumber()
        );

        System.out.println(
            "Previous Status: " + oldStatus
        );

        System.out.println(
            "New Status: " + selectedOrder.getStatus()
        );
    }

    private static void displayPreviousOrders(
            List<Order> orders) {

        System.out.println("\n--- PREVIOUS CUSTOMER ORDERS ---");

        if (orders.isEmpty()) {
            System.out.println(
                "No saved orders are available in this session."
            );

            System.out.println(
                "Select option 3 to create an order first."
            );
            return;
        }

        System.out.println(
            "Saved orders in this session: " + orders.size()
        );

        for (Order order : orders) {
            System.out.println(
                "\n-------------------------------------------"
            );

            System.out.println(
                "Order Number: #" + order.getOrderNumber()
            );

            System.out.println(
                "Current Status: " + order.getStatus()
            );

            System.out.printf(
                "%-22s %5s %12s%n",
                "Food item",
                "Qty",
                "Amount (EUR)"
            );

            for (Map.Entry<MenuItem, Integer> entry
                    : order.getItems().entrySet()) {

                MenuItem item = entry.getKey();
                int quantity = entry.getValue();

                BigDecimal amount = item.getPrice()
                    .multiply(BigDecimal.valueOf(quantity));

                System.out.printf(
                    "%-22s %5d %12.2f%n",
                    item.getName(),
                    quantity,
                    amount
                );
            }

            System.out.printf(
                "TOTAL: EUR %.2f%n",
                order.calculateTotal()
            );
        }

        System.out.println(
            "-------------------------------------------"
        );

        System.out.println(
            "Order history displayed successfully."
        );

        System.out.println(
            "Return to the main menu to choose another action."
        );
    }
}