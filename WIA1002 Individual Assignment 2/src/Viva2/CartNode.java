package Viva2;

//Tan Wei Feng 25005493 - 25/4/2026

public class CartNode{
    //Instance variable
    public Product product;
    int quantity; 
    public CartNode next;
    
    //Default Constructor
    public CartNode(){
        this(null,0);
    }
    
    //Constructor
    public CartNode(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
        this.next = null;
    }
    
    //Getter
    public int getQuantity(){
        return quantity;
    }
    
}
