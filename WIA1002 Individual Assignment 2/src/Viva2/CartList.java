package Viva2;

//Tan Wei Feng 25005493 - 25/4/2026

//Singly LL + stack concept
public class CartList{
    // instance variable
    private CartNode head;
    private CartNode tail;
    private int size;
    
    //this part help to execute undo when 2 same item added and we only want to undo newest added
    private class CartAction{
        int productId;
        int quantityAdded;
        public CartAction(int productId, int quantityAdded) {
            this.productId = productId;
            this.quantityAdded = quantityAdded;
        }
    }
    private class ActionNode {
        CartAction action;
        ActionNode next;
        ActionNode(CartAction action) { 
            this.action = action; 
            this.next = null;
        }
    }
    private ActionNode usHead; 
    
    //constructor
    public CartList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    //add item to cart, the head of LL only (stack)
    public void addItem(Product p, int qty) {
        CartNode existing = findItem(p.getId());
        if (existing != null){//exist
            existing.quantity += qty;
        } 
        else{//new item
            CartNode newNode = new CartNode(p, qty);
            if (isEmpty()) {
                head = tail = newNode;
            } else {
                newNode.next = head;
                head = newNode;
            }
            size++;
        }
        ActionNode newAction = new ActionNode(new CartAction(p.getId(), qty)); //since undo method only to remove latest added, so only needed in addItem method
        newAction.next = usHead;
        usHead = newAction;
    }
    
    //remove node based on the id 
    public void removeItem(int productId){
        if (isEmpty()) //empty LL
            return;
        if (head.product.getId() == productId){
            if (head == tail){
                head = tail = null; //only one node existed
            } 
            else {
                head = head.next; //more than 1 node, shift head to the next node
            }
            size--;
            return;
        }
        CartNode current = head;
        while (current.next != null){
            if (current.next.product.getId() == productId) {
                //removing the tail, update the tail pointer to current
                if (current.next == tail){
                    tail = current;
                }
                //bypass the node to be deleted
                current.next = current.next.next;
                size--;
                return;
            }
            current = current.next;
        }
    }
    
    //update in cart item quantity
    public void updateQuantity(int productId, int newQty){
        CartNode node = findItem(productId);
        if (node != null) 
            node.quantity = newQty;
    }
    
    //support method to find item based on id
    public CartNode findItem(int productId){
        CartNode current = head;
        while (current != null){
            if (current.product.getId() == productId) 
                return current;
            current = current.next;
        }
        return null;
    }
    
    //display all item in cart
    public void displayCart(){
        if (isEmpty()){
            System.out.println("Cart is empty.");
            return;
        }
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Item", "Qty", "Price", "Subtotal");
        System.out.println("------------------------------------------------------------");
        CartNode current = head;
        while (current != null){
            double sub = current.product.getPrice() * current.quantity;
            System.out.printf("%-20s %-10d %-10.2f %-10.2f\n", 
                current.product.getName(), current.quantity, current.product.getPrice(), sub);
            current = current.next;
        }
        System.out.println("------------------------------------------------------------");
        System.out.println("Total item: " + getSize());
        System.out.println("Total: RM" + calculateTotal());
        System.out.println("------------------------------------------------------------");
    }
    
    //calculate total price for everything
    public double calculateTotal(){
        double total = 0;
        CartNode current = head;
        while (current != null){
            total += (current.product.getPrice() * current.quantity);
            current = current.next;
        }
        return total;
    }
    
    //clear cart
    public void clear(){
        head = tail = null;
        usHead = null;
        size = 0;
    }
    
    //undo last added item, for addItem method, we only add on head, so this method we remove head only. similar to pop (stack concept)
    public Product undo() {
        if (usHead == null) {
            return null;
        }
        CartAction lastAction = usHead.action;
        usHead = usHead.next;
        CartNode cartItem = findItem(lastAction.productId);
        if (cartItem != null) {
            cartItem.quantity -= lastAction.quantityAdded;
            if (cartItem.quantity <= 0) {
                removeItem(lastAction.productId);
            }
            cartItem.product.setStock(cartItem.product.getStock() + lastAction.quantityAdded);
            return cartItem.product;
        }
        return null;
    }
    
    //return num of item in cart
    public int getSize() { 
        return size; 
    }
    
    //check if cart is empty
    public boolean isEmpty(){ 
        return head == null; 
    }
    
    //getter for traversal
    public CartNode getHead(){
        return head;
    }
}