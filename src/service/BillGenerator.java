package service;

import java.util.List;
import model.FoodItem;
import model.Invoice;

public class BillGenerator {

    // Generate bill
    public Invoice generateBill(int orderId, List<FoodItem> items) {

        double total = 0;

        for (FoodItem item : items) {
            total += item.getPrice() * item.getQuantity();
        }

        double tax = total * 0.10; // 10% tax
        double finalAmount = total + tax;

        return new Invoice(orderId, items, total, tax, finalAmount);
    }

    // Print bill
    public void printBill(Invoice invoice) {

        System.out.println("\n===== QUICKBITE INVOICE =====");
        System.out.println("Order ID: " + invoice.getOrderId());

        System.out.println("\nItems:");
        for (FoodItem item : invoice.getItems()) {
            System.out.println(item.getName() + " x " + item.getQuantity() + " = ₹" +
                    (item.getPrice() * item.getQuantity()));
        }

        System.out.println("\nTotal: ₹" + invoice.getTotalAmount());
        System.out.println("Tax (10%): ₹" + invoice.getTax());
        System.out.println("Final Amount: ₹" + invoice.getFinalAmount());

        System.out.println("=============================\n");
    }
}