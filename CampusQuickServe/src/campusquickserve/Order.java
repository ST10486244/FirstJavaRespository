/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusquickserve;

/**
 *
 * @author lab_services_student
 */
public class Order {
    // Encapsulation: Private attributes [cite: 54, 83]
    private String customerName;
    private String studentNumber;
    private String itemOrdered;
    private int quantity;
    private double pricePerItem;
    
    // Constant for VAT [cite: 41]
    private final double VAT_RATE = 0.15;

    // Constructor [cite: 55]
    public Order(String name, String id, String item, int qty, double price) {
        this.customerName = name;
        this.studentNumber = id;
        this.itemOrdered = item;
        this.quantity = qty;
        this.pricePerItem = price;
    }

    // Calculation Methods [cite: 56]
    public double calculateSubtotal() {
        return quantity * pricePerItem;
    }

    // Part 4: Discount logic (10% if qty > 3) [cite: 78, 84]
    public double calculateDiscount() {
        if (quantity > 3) {
            return calculateSubtotal() * 0.10;
        }
        return 0.00;
    }

    public double calculateVAT() {
        // VAT applied after discount 
        double discountedAmount = calculateSubtotal() - calculateDiscount();
        return discountedAmount * VAT_RATE;
    }

    public double calculateTotal() {
        return (calculateSubtotal() - calculateDiscount()) + calculateVAT();
    }

    // Getters for display 
    public String getCustomerName() { return customerName; }
    public String getStudentNumber() { return studentNumber; }
    public String getItemOrdered() { return itemOrdered; }
    public int getQuantity() { return quantity; }
    public double getPricePerItem() { return pricePerItem; }
}
