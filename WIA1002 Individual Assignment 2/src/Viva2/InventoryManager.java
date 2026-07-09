package Viva2;

//Tan Wei Feng 25005493 - 25/4/2026

import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;

public class InventoryManager{
    //Data Structure - ArrayList
    private ArrayList<Product> inventory = new ArrayList<>();
    
    //Methods
    //Load data from txt file and store in ArrayList
    public void loadFromFile(String filename){
        try (Scanner sc = new Scanner(new File(filename))) {
            while (sc.hasNextLine()){
                String[] data = sc.nextLine().split(",");
                // Format: ID, Name, Price, Stock
                inventory.add(new Product(
                    Integer.parseInt(data[0].trim()), 
                    data[1].trim(), 
                    Double.parseDouble(data[2].trim()), 
                    Integer.parseInt(data[3].trim())
                ));
            }
        } catch (FileNotFoundException e){
            System.out.println("Inventory file not found. Starting with empty list.");
        }
    }
    
    //Write to txt file from ArrayList
    public void saveToFile(String filename){
        try (PrintWriter pw = new PrintWriter(new File(filename))){
            for (Product p : inventory){
                pw.println(p.getId() + "," + p.getName() + "," + p.getPrice() + "," + p.getStock());
            }
        } catch (IOException e){
            System.out.println("Error saving to file.");
        }
    }
    
    //add new product to ArrayList(Inventory)
    public void addProduct(Product p){
        if (getProductById(p.getId()) == null) {
            inventory.add(p);
            System.out.println(p.getName()+ " with ID "+p.getId() +" added.");
        } 
        else {
            System.out.println("Duplicate ID found!");
        }
    }
    
    //Remove product from ArrayList(Inventory) based on id
    public void removeProduct(int id){
        Product p = getProductById(id);
        if (p != null){
            inventory.remove(p);
            System.out.println(p.getName()+ " with ID "+id +" removed.");
        } 
        else{
            System.out.println("Product not found.");
        }
    }
    
    //Search product in ArrayList(Inventory) using id, use support method
    public Product searchById(int id){
        return getProductById(id);
    }
    
    //Search metching product in ArrayList(Inventory) using name
    public ArrayList<Product> searchByName(String name){
        ArrayList<Product> matches = new ArrayList<>();
        for (Product p : inventory){
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                matches.add(p);
            }
        }
        return matches;
    }
    
    //update new stock quantity in ArrayList(Inventory)
    public void updateStock(int id, int newStock){
        Product p = getProductById(id);
        if (p != null){
            p.setStock(newStock);
            System.out.println("Stock for "+ p.getName()+ " with ID "+id +" updated to "+ p.getStock());
        } 
        else{
            System.out.println("Product not found.");
        }
    }
    
    //Display all item in ArrayList(Inventory)
    public void displayAll(){
        System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Name", "Price", "Stock");
        System.out.println("------------------------------------------------------------");
        for (Product p : inventory) {
            System.out.println(p.toString());
        }
        System.out.println("------------------------------------------------------------");
    }
    
    //support method to search using id
    public Product getProductById(int id){
        for (Product p : inventory) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
    
    //check product availability (check before add to cart)
    public boolean isAvailable(int id, int requestedQty){
        Product p = getProductById(id);
        return p != null && p.getStock() >= requestedQty;
    }
}
