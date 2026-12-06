package org.example.ReceiptClassess;

import org.example.OrderClassItems.Order;
import org.example.OrderClassItems.OrderTaker;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManger {
    public static void ReceiptSaver(Receipt receipt){
        try {
            File folder = new File("src/main/resources/Receipts");
            if(!folder.exists()){
                folder.mkdir();
            }
            String fileName = "src/main/resources/Receipts/" + receipt.getOrder().getOrderDate()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileName));
            Order order = receipt.getOrder();
            DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

            bufferedWriter.write("=".repeat(40) + "\n");
            bufferedWriter.write(" ".repeat(15) + "KABOB DELI\n");
            bufferedWriter.write("=".repeat(40) + "\n");
            bufferedWriter.write("Date: " + order.getOrderDate().format(dateFormat) + "\n");
            bufferedWriter.write("-".repeat(40) + "\n");
            bufferedWriter.write("ORDER DETAILS\n");
            bufferedWriter.write("-".repeat(40) + "\n");

            if (order.getItems().isEmpty()) {
                bufferedWriter.write("No Items.\n");

            } else {
                for (OrderTaker item : order.getItems()) {
                    bufferedWriter.write(item.getDescription() + "\n");
                    bufferedWriter.write(String.format("Price: $%.2f%n", item.getPrice()));
                    bufferedWriter.write("-".repeat(40) + "\n");
                }
            }
            bufferedWriter.write(String.format("TOTAL: $%.2f%n", order.getTotal()));

            bufferedWriter.write("=".repeat(40) + "\n");
            bufferedWriter.write(" ".repeat(10) + "THANK YOU FOR YOUR ORDER!\n");
            bufferedWriter.write("=".repeat(40) + "\n");
            System.out.println("Receipt saved successfully!");
            bufferedWriter.close();
        } catch (IOException ex) {
            System.out.println("Could not read the file. ");
            System.out.println("-".repeat(40));
        } catch (Exception ex) {
            System.out.println("Error when handling the data.");
            System.out.println("-".repeat(40));
        }
    }
}
