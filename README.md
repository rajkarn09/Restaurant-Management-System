# Restaurant Management System

A Java console application for managing a restaurant menu and customer orders. Staff can enter food items, create orders, check bills, update order statuses, and view orders placed during the current session.

## Features

- **Add food items** with a name and price in euros.
- **View the menu** with item names and prices.
- **Create customer orders** by selecting menu items and entering quantities.
- **Calculate bills** for existing orders, with quantities, unit prices, line amounts, and a total.
- **Update order statuses** to Pending, Preparing, Ready, or Completed.
- **View previous orders** from the current session, including their items, totals, and latest statuses.

## Requirements

- Java Development Kit (JDK) 17
- A terminal or command prompt

The application has no external library or database requirements. It was developed and tested using Java 17 and Visual Studio Code on Windows.

## Project files

```text
src/
  MenuItem.java
  Menu.java
  Order.java
  RestaurantManagementSystem.java
README.md
```

- `MenuItem.java` stores a food item's name and price and checks the entered values.
- `Menu.java` holds the available menu items.
- `Order.java` stores selected items, quantities, and order status, and calculates the bill.
- `RestaurantManagementSystem.java` runs the console menu and handles user input.

## How to run

Open a terminal in the project folder, where the `src` directory is located.

**1. Compile the Java files**

```bash
javac src/MenuItem.java src/Menu.java src/Order.java src/RestaurantManagementSystem.java
```

**2. Start the application**

```bash
java -cp src RestaurantManagementSystem
```

The main menu appears in the terminal. Enter the number of the action you want to perform. Enter `0` to exit.

## How to use it

1. Choose **1** to add food items. Enter each name and price separately.
2. Choose **2** to check that the items appear on the menu.
3. Choose **3** to create an order. Select items by their menu numbers and enter the quantities requested.
4. Choose **4** and enter an order number to view its itemised bill.
5. Choose **5** and enter an order number to change its status.
6. Choose **6** to see all orders saved during the current session.

For example, a menu containing Butter Chicken at EUR 12.00, Naan at EUR 4.00, and Rice at EUR 10.00 gives a total of **EUR 30.00** for one Butter Chicken, two Naan, and one Rice.

## Validation and testing

The application was checked through the terminal using menu creation, order creation, bill calculation, status changes, and order history. Additional checks covered invalid order numbers, invalid status selections, prices with more than two decimal places, and quantities exceeding the Java integer limit.

Prices use `BigDecimal` for decimal calculations. Invalid inputs are handled with messages rather than being accepted as valid order information.

## Limitations

Menu items and orders are held in memory. **They are not saved after the application closes.** Order numbers and previous-order history apply only to the current session.

Order statuses are selected manually. The application does not enforce a fixed sequence between Pending, Preparing, Ready, and Completed.
