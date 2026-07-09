package Viva2;

//Tan Wei Feng 25005493 - 25/4/2026

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

//test class
public class GroceryStoreSystem{
    public static void main(String[] args){
        InventoryManager im = new InventoryManager();
        CartList cart = new CartList();
        Scanner sc = new Scanner(System.in);
        String filename = "inventory.txt";

        im.loadFromFile(filename);
        
        boolean running = true;
        while(running){
            try{
                //main menu
                System.out.println("\n--- UM GROCERY STORE SYSTEM ---");
                System.out.println("1. Inventory Management Module");
                System.out.println("2. Shopping Cart Module");
                System.out.println("3. Save and Exit");
                System.out.print("Choice: ");
                int moduleChoice = sc.nextInt();
                sc.nextLine();
                System.out.println("------------------------------------------------------------");

                if (moduleChoice == 1){
                    handleInventoryModule(im, sc, filename);
                } 
                else if(moduleChoice == 2){
                    handleCartModule(im, cart, sc, filename);
                } 
                else if(moduleChoice == 3){
                    im.saveToFile(filename);
                    running = false;
                }
                else{
                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
                    System.out.println("------------------------------------------------------------");
                }
            } catch(InputMismatchException e){ //exception hancling
                System.out.println("------------------------------------------------------------");
                System.out.println("Error: Invalid input. Please enter a number.");
                System.out.println("------------------------------------------------------------");
                sc.nextLine();
            }
        }
        System.out.println("System exited. Thank you!");
        sc.close();
    }

    //Inventory part
    private static void handleInventoryModule(InventoryManager im, Scanner sc, String filename) {
        boolean back = false;
        while (!back) {
            //menu
            System.out.println("\n--- INVENTORY MANAGEMENT ---");
            System.out.println("1. Display All Products\t\t2. Add New Product\t\t3. Remove Product");
            System.out.println("4. Update Stock\t\t\t5. Search by ID\t\t\t6. Search by Name");
            System.out.println("7. Back to Main Menu");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            System.out.println("------------------------------------------------------------");

            switch (choice) {
                case 1 -> {
                    System.out.println("Display All Item in Inventory");
                    System.out.println("------------------------------------------------------------");
                    im.displayAll(); 
                }
                case 2 -> {
                    System.out.println("Add New Product in Inventory");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter ID: "); 
                    int id = sc.nextInt(); 
                    sc.nextLine();
                    System.out.print("Enter Name: "); 
                    String name = sc.nextLine();
                    System.out.print("Enter Price: "); 
                    double price = sc.nextDouble();
                    System.out.print("Enter Stock: "); 
                    int stock = sc.nextInt();
                    im.addProduct(new Product(id, name, price, stock)); 
                    System.out.println("------------------------------------------------------------");
                }
                case 3 -> {
                    System.out.println("Remove Product from Inventory");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter ID to remove: ");
                    int id = sc.nextInt();
                    im.removeProduct(id); 
                    System.out.println("------------------------------------------------------------");
                }
                case 4 -> {
                    System.out.println("Update Stock in Inventory");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter ID: "); 
                    int id = sc.nextInt();
                    System.out.print("Enter New Stock: "); 
                    int stock = sc.nextInt();
                    im.updateStock(id, stock); 
                    System.out.println("------------------------------------------------------------");
                }
                case 5 -> {
                    System.out.println("Search with ID in Inventory");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter ID to search: ");
                    int id = sc.nextInt();
                    Product p = im.searchById(id); 
                    if (p!=null){
                        System.out.println("------------------------------------------------------------");
                        System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Name", "Price", "Stock");
                        System.out.println("------------------------------------------------------------");
                        System.out.println(p);
                    }
                    else{
                        System.out.println("Product not found.");
                    }
                    System.out.println("------------------------------------------------------------");
                }
                case 6 -> {
                    System.out.println("Search with Name in Inventory");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter Name/Partial Name: ");
                    String name =sc.nextLine();
                    ArrayList<Product> matches = im.searchByName(name);
                    if (matches.isEmpty()) 
                        System.out.println("No matches found.");
                    else {
                        System.out.println("------------------------------------------------------------");
                        System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Name", "Price", "Stock");
                        System.out.println("------------------------------------------------------------");
                        for (Product p: matches){
                            System.out.println(p);
                        }
                        System.out.println("------------------------------------------------------------");
                    }
                }
                case 7 -> {
                    System.out.println("Back to Main Menu");
                    System.out.println("------------------------------------------------------------");
                    im.saveToFile(filename);
                    back = true;
                }
                default ->{
                    System.out.println("Invalid Choice");
                    System.out.println("------------------------------------------------------------");
                }
            }
        }
    }

    //Cart part
    private static void handleCartModule(InventoryManager im, CartList cart, Scanner sc, String filename) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- SHOPPING CART ---");
            System.out.println("1.  Display All Products\t2.  View Cart\t\t\t3.  Search ID (Inv)");
            System.out.println("4.  Search Name (Inv)\t\t5.  Search ID (Cart)\t\t6.  Add Item to Cart");
            System.out.println("7.  Undo Last Add\t\t8.  Update Quantity\t\t9.  Remove from Cart ");
            System.out.println("10. Checkout\t\t\t11. Clear Cart\t\t\t12. Back to Main Menu");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            System.out.println("------------------------------------------------------------");

            switch (choice) {
                case 1 -> {
                    System.out.println("Display All Item in Inventory");
                    System.out.println("------------------------------------------------------------");
                    im.displayAll(); 
                }
                case 2 -> {
                    System.out.println("View Cart");
                    System.out.println("------------------------------------------------------------");
                    cart.displayCart(); 
                }
                case 3 -> {
                    System.out.println("Search with ID in Inventory");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter ID to search: ");
                    int id = sc.nextInt();
                    Product p = im.searchById(id); 
                    if (p!=null){
                        System.out.println("------------------------------------------------------------");
                        System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Name", "Price", "Stock");
                        System.out.println("------------------------------------------------------------");
                        System.out.println(p);
                    }
                    else{
                        System.out.println("Product not found.");
                    }
                    System.out.println("------------------------------------------------------------");
                }
                case 4 -> {
                    System.out.println("Search with Name in Inventory");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter Name/Partial Name: ");
                    String name =sc.nextLine();
                    ArrayList<Product> matches = im.searchByName(name);
                    if (matches.isEmpty()) 
                        System.out.println("No matches found.");
                    else {
                        System.out.println("------------------------------------------------------------");
                        System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Name", "Price", "Stock");
                        System.out.println("------------------------------------------------------------");
                        for (Product p: matches){
                            System.out.println(p);
                        }
                        System.out.println("------------------------------------------------------------");
                    }
                }
                case 5 -> {
                    System.out.println("Search with ID in Cart");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter ID to find in Cart: ");
                    int id = sc.nextInt();
                    CartNode node = cart.findItem(id); 
                    if (node != null) 
                        System.out.println("In Cart: " + node.product.getName() + " \nQty: " + node.quantity);
                    else 
                        System.out.println("Item not in cart.");
                    System.out.println("------------------------------------------------------------");
                }
                case 6 -> {
                    System.out.println("Add Item to Cart");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Product ID: "); 
                    int id = sc.nextInt();
                    System.out.print("Quantity: "); 
                    int qty = sc.nextInt();
                    if (im.isAvailable(id, qty)) { 
                        Product p = im.getProductById(id);
                        p.setStock(p.getStock() - qty); 
                        cart.addItem(p, qty); 
                        System.out.println("Added "+qty+" "+p.getName()+" to cart.");
                    } 
                    else {
                        System.out.println("Insufficient stock or invalid ID.");
                    }
                    System.out.println("------------------------------------------------------------");
                }
                case 7 -> {
                    System.out.println("Undo Adding Cart");
                    System.out.println("------------------------------------------------------------");
                    Product p = cart.undo();
                    if (p != null) 
                        System.out.println("Undone: " + p.getName());
                    else
                        System.out.println("Nothing to undo.");
                    System.out.println("------------------------------------------------------------");
                }
                case 8 -> {
                    System.out.println("Update Quantity in Cart");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();
                    CartNode node = cart.findItem(id);
                    if (node != null) {
                        int oldQty = node.getQuantity();
                        int diff = newQty - oldQty;
                        if (diff > 0) {
                            if (im.isAvailable(id, diff)) {
                                node.product.setStock(node.product.getStock() - diff);
                                cart.updateQuantity(id, newQty);
                            } else {
                                System.out.println("Insufficient stock.");
                            }
                        } 
                        else {
                            node.product.setStock(node.product.getStock() + (-diff));
                            cart.updateQuantity(id, newQty);
                        }
                        System.out.println("Quantity updated.");
                    } else {
                        System.out.println("Item not found in cart.");
                    }
                }
                case 9 -> {
                    System.out.println("Remove Item from Cart");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Product ID to remove: ");
                    int id = sc.nextInt();
                    CartNode node = cart.findItem(id);
                    if (node != null) {
                        node.product.setStock(node.product.getStock() + node.quantity);
                        cart.removeItem(id);
                        System.out.println("Removed item with ID " + id + " from cart.");
                    } else {
                        System.out.println("No such item in cart.");
                    }
                    System.out.println("------------------------------------------------------------");
                }
                case 10 -> {
                    System.out.println("Check Out");
                    System.out.println("------------------------------------------------------------");
                    System.out.println("\n--- FINAL BILL ---");
                    cart.displayCart();
                    System.out.print("Confirm Checkout? (y/n): ");
                    if (sc.next().equalsIgnoreCase("y")) {
                        im.saveToFile(filename); 
                        cart.clear(); 
                        System.out.println("Checkout successful. Inventory saved.");
                        back = true;
                    }
                }
                case 11 -> {
                    System.out.println("Clear Cart");
                    System.out.println("------------------------------------------------------------");
                    CartNode current = cart.getHead(); 
                    while (current != null) {
                        Product p = current.product;
                        p.setStock(p.getStock() + current.quantity);
                        current = current.next;
                    }
                    cart.clear();
                }
                case 12 -> {
                    System.out.println("Quit Shopping");
                    System.out.println("------------------------------------------------------------");
                    CartNode current = cart.getHead(); 
                    while (current != null) {
                        Product p = current.product;
                        p.setStock(p.getStock() + current.quantity);
                        current = current.next;
                    }
                    cart.clear();
                    back = true;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    System.out.println("------------------------------------------------------------");
                }
            }
        }
    }
}
/**MCQ Answers
 * 1.B
 * 2.C
 * 3.B
 * 4.B
 * 5.A
 * 6.B
 */