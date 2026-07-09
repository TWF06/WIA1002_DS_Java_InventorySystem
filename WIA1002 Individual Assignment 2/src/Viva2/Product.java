package Viva2;

//Tan Wei Feng 25005493 - 25/4/2026

//Serializable interface to allow object to be convert to byte stream
import java.io.Serializable;

public class Product implements Serializable{
    //Instance variables
    private int id; 
    private String name; 
    private double price;
    private int stock; 

    //Constructor
    public Product(int id, String name, double price, int stock){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    //Getters
    public int getId(){ 
        return id; 
    }
    
    public String getName(){ 
        return name;
    }
    
    public double getPrice(){ 
        return price; 
    }
    
    public int getStock(){
        return stock; 
    }
    
    //Setters
    public void setId(int id){ 
        this.id = id; 
    }
    
    public void setName(String name){ 
        this.name = name; 
    }
    
    public void setPrice(double price){ 
        this.price = price; 
    }
    
    public void setStock(int stock){ 
        this.stock = stock; 
    }

    //toString Method
    @Override
    public String toString(){
        return String.format("%-10d %-20s %-10.2f %-10d", id, name, price, stock);
    }
}
