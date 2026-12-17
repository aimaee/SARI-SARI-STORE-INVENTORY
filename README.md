
# Sari-Sari Store Inventory System

A simple, console-based inventory management application built in Java. Designed to help small neighborhood retail stores (*sari-sari* stores) track products, manage stock levels, process sales, and monitor low-stock items.

## Features

* **Add Product:** Register new items with a product name, price (in PHP `₱`), and initial stock quantity (includes basic validation against negative numbers).
* **Search Product:** Look up specific items by name (case-insensitive) to check their current price and available stock.
* **Restock Product:** Increase the stock quantity of an existing item.
* **Sell Product:** Deduct sold quantities from inventory, with built-in checks to prevent selling more stock than what is available.
* **View Inventory & Low Stock Alerts:** Display all registered products along with automatic warnings (`LOW STOCK! Need restock!`) for items with 5 or fewer units remaining.

## Prerequisites

* **Java Development Kit (JDK):** Version 8 or higher.
* **IDE (Optional):** Apache NetBeans, IntelliJ IDEA, Eclipse, or any standard terminal/command prompt.

## How to Run

### Using Apache NetBeans
1. Open the project folder (`SariSariStoreInventory`) in NetBeans.
2. Locate `SariSariStoreInventory.java` under `com.mycompany.sarisaristoreinventory`.
3. Right-click the file and select **Run File** (or press `Shift + F6`).

### Using the Command Line / Terminal
1. Navigate to the directory containing your `com` folder:
   ```bash
   cd path/to/src/main/java
   ```
2. Compile the Java file:
   ```bash
   javac com/mycompany/sarisaristoreinventory/SariSariStoreInventory.java
   ```
3. Run the application:
   ```bash
   java com.mycompany.sarisaristoreinventory.SariSariStoreInventory
   ```

## Usage Example

```text
1.Add Product  
2.Search Product 
3.Restock Product  
4.Sell Product  
5.View  Product 
6.Exit
Choose number: 1
Name: Lucky Me Pancit Canton
Price: 15
Stock: 20
Added!
```

## Notes & Known Limitations

* **Compilation Note:** In the current source code, the `Product` class is declared as `static` at the top level (`static class Product`). If your compiler throws an error (`modifier static not allowed here`), remove the `static` keyword so it reads `class Product`.
* **In-Memory Storage:** Data is stored in an `ArrayList` during runtime and will reset once the program exits.
* **Input Handling:** Ensure numeric inputs (menu choices, prices, quantities) are entered as valid numbers to avoid `InputMismatchException`.

## Author

* **Ochigue**
* **Legurpa**
* **Aniasco**
* **Dela Vega**

