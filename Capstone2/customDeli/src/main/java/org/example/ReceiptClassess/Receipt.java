package org.example.ReceiptClassess;


import org.example.OrderClassItems.Order;
import org.example.OrderClassItems.OrderTaker;

import java.time.format.DateTimeFormatter;

public class Receipt {
    private Order order;

    public Receipt(Order order){this.order = order;}
    public Order getOrder(){ return order; }
    public void receiptPrinter(){

        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
        System.out.println("=".repeat(40));
        System.out.println(" ".repeat(15)+ "=KABOB DELI");
        System.out.println("=".repeat(40));

        System.out.println("Date: " + order.getOrderDate().format(dateFormat));
        System.out.println("-".repeat(40));

        System.out.println("ORDER DETAILS");
        System.out.println("-".repeat(40));
        if(order.getItems().isEmpty()){
            System.out.println("No Items.");
        }else {
            for (OrderTaker item : order.getItems()) {
                System.out.println(item.getDescription());
                System.out.printf("Price: $%.2f%n", item.getPrice());
            }
        }
        System.out.println("-".repeat(40));
        System.out.printf("TOTAL: $%.2f%n", order.getTotal());
        System.out.println("=".repeat(40));
        System.out.println(" ".repeat(10)+ "THANK YOU FOR YOUR ORDER!");
        System.out.println("=".repeat(40));
    }
}
