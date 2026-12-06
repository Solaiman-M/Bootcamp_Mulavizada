package org.example.InterfaceClass;

import jdk.swing.interop.SwingInterOpUtils;
import org.example.DrinkClassItems.Drink;
import org.example.DrinkClassItems.DrinkType;
import org.example.KabobClassItems.*;
import org.example.OrderClassItems.Order;
import org.example.ReceiptClassess.Receipt;
import org.example.ReceiptClassess.ReceiptFileManger;
import org.example.SideDishClassItems.SideDish;
import org.example.SideDishClassItems.SideType;
import org.example.SignatureItemClass.SignatureItem;
import org.example.SignatureItemClass.SignatureMenu;


import java.awt.*;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order currentOrder = new Order();

    public void start(){
        while (true){
            displayHomeScreen();
            int choice = readInt("Enter your choice: ",0,1);
            if(choice == 1){
                currentOrder = new Order();
                displayOrderScreen();
            } else if (choice == 0) {
                displayHeader("THANK YOU!");
                System.out.println("Thank you for visiting ARSALAN Kabob Deli!");
                System.out.println("Have a wonderful day!");
                break;
            }
        }
    }
    public void displayHomeScreen(){
        displayHeader("ARSALAN KABOB DELI");
        System.out.println("Welcome! What would you like to do?");
        System.out.println();
        System.out.println(" [1] New Order");
        System.out.println(" [0] Exit");
        System.out.println("=".repeat(42));
    }
    public void displayOrderScreen(){
        while(currentOrder != null){
            displayHeader("ORDER MENU");
            System.out.println(" [1] Add Kabob");
            System.out.println(" [2] Add Drink");
            System.out.println(" [3] Add Side");
            System.out.println(" [4] Checkout");
            System.out.println(" [0] Cancel Order");
            System.out.println("=".repeat(42));
            int choice = readInt("Enter Your Choice: ",0,4);
            switch (choice){
                case 1:
                    currentOrder = new Order();
                    kabobMeal();
                    break;
                case 2:

                    addDrink();
                    break;
                case 3:
                    addSideDish();
                    break;
                case 4:
                    checkOut();
                    break;
                case 0:
                    currentOrder.clearOrder();
                    System.out.println("Order Cancelled.");
                    System.out.println("Returning to Home Menu...");
                    break;
                default:
                    System.out.println("Wrong Entry!");
                    break;
            }
            if(currentOrder.isEmpty()){
                System.out.println("Your order is empty.");
                break;
            }
        }
    }
    public void kabobMeal(){
        displayHeader("KABOB MENU");

        KabobType[] kabobTypes = KabobType.values();
        for(int i = 0; i < kabobTypes.length; i++){
            System.out.println("["+ (i+1) + "]" + kabobTypes[i].getDisplayName());//display kabob
        }
        System.out.println("=".repeat(42));
        int choice = readInt("Choose your kabob: ", 1, kabobTypes.length);
        KabobType kabobType = kabobTypes[choice - 1];

        displayHeader("MEAL SIZE");
        MealSize[] sizes = MealSize.values();
        for(int i = 0; i < sizes.length; i++){
            System.out.println("["+ (i+1) + "]" + sizes[i]);//display Kabob size
        }
        System.out.println("=".repeat(42));
        choice = readInt("Choose meal size: ",1,sizes.length);
        MealSize mealSize = sizes[choice - 1];

        displayHeader("RICE SELECTION");
        RiceType[] riceTypes = RiceType.values();
        for(int i = 0; i < riceTypes.length; i++){
            System.out.println("["+ (i+1) + "]"+ riceTypes[i].getDisplayName());//display Kabob size
        }
        System.out.println("=".repeat(42));
        choice = readInt ("Choose Rice: ",1,riceTypes.length);
        RiceType riceType = riceTypes[choice -1];


        Kabob kabob = new Kabob(kabobType,mealSize,riceType);
        addsOnRegular(kabob);
        addSauces(kabob);
        premiumAddOns(kabob);
        currentOrder.addItem(kabob);
        System.out.println("Kabob successfully added to your order!");
    }
    public void addsOnRegular(Kabob kabob){
        RegularAddOn[] addOns = RegularAddOn.values();
        displayHeader("REGULAR ADD-ONS");
        for(int i = 0; i < addOns.length; i++){
            System.out.println("["+ (i+1) + "]"+addOns[i].getDisplayName());
        }
        System.out.println();
        System.out.println("[0] Done");
        System.out.println("=".repeat(42));
        while (true){
            int choice = readInt("Choose an add-on ([0] to Finish): ",0,addOns.length);
            if(choice == 0) {
                break;
            }
            RegularAddOn selectedAddON = addOns[choice -1];
            kabob.addRegularAddon(selectedAddON);
            System.out.println( selectedAddON.getDisplayName()+ " 1added.");
        }
    }
    private void addSauces(Kabob kabob){
        SauceType[] sauceTypes = SauceType.values();
        displayHeader("SAUCES");
        for(int i = 0; i < sauceTypes.length; i++){
            System.out.println("["+ (i+1) + "]" +sauceTypes[i].getDisplayName());
        }
        System.out.println();
        System.out.println("[0] Done");
        System.out.println("=".repeat(42));
        while (true){
            int choice = readInt("Choose an add-on ([0] to Finish): ",0,sauceTypes.length);
            if(choice == 0) {
                break;
            }
            kabob.addSauce(sauceTypes[choice-1]);
            SauceType selectedAddON = sauceTypes[choice -1];
            kabob.addSauce(selectedAddON);
            System.out.println( selectedAddON.getDisplayName()+ " added.");
        }
    }
    private void premiumAddOns(Kabob kabob){
        PremiumAddOn[] pAddOns = PremiumAddOn.values();
        displayHeader("PREMIUM ADD-ONS");
        for(int i = 0; i < pAddOns.length; i++){
            System.out.println("["+ (i+1) + "]" +pAddOns[i].getDisplayName()+" - $" + pAddOns[i].getPrice());
        }
        System.out.println();
        System.out.println("[0] Done");
        System.out.println("=".repeat(42));
        while (true){
            int choice = readInt("Choose a premium add-on ([0] to Finish): ",0,pAddOns.length);
            if(choice == 0) {
                break;
            }
            PremiumAddOn premiumAddOn = pAddOns[choice -1];
            System.out.println("-".repeat(40));
            int quantity = readInt("Enter Quantity: ",1,99);
            PremiumAddOnItem addOnItem = new PremiumAddOnItem(premiumAddOn,quantity);

            kabob.addPremiumAddOn(addOnItem);
            System.out.println( premiumAddOn.getDisplayName()+ " x " + quantity +" added!");
        }
    }
    private void addDrink(){
        displayHeader("DRINKS MENU");
        DrinkType[] drinks = DrinkType.values();
        for(int i = 0; i < drinks.length; i++){
            System.out.println("["+ (i+1) + "]" +drinks[i].getDisplayName());
        }
        int choice = readInt("Choose a drink: ",1,drinks.length);
        DrinkType drinkType = drinks[choice -1];

        displayHeader("Drink SIZE");
        MealSize[] sizes = MealSize.values();

        for(int i = 0; i < sizes.length; i++){
            System.out.println("["+ (i+1) + "]"+ sizes[i]);//display Kabob size
        }
        choice = readInt("Choose meal size: ",1,sizes.length);
        MealSize mealSize = sizes[choice - 1];
        Drink drink = new Drink(drinkType,mealSize);
        currentOrder.addItem(drink);
        System.out.println("Drink successfully added to your order!");
    }
    private void addSideDish(){
        displayHeader("SIDE DISH");
        SideType[] sides = SideType.values();
        for(int i = 0; i < sides.length; i++){
            System.out.println("["+ (i+1) + "]" +sides[i].getDisplayName() + " - $"+sides[i].getPrice());
        }
        System.out.println("=".repeat(42));
        int choice = readInt("Choose a side: ",1,sides.length);
        SideDish sideDish = new SideDish(sides[choice -1]);
        currentOrder.addItem(sideDish);
        System.out.println("Side successfully added to your order!");
    }
    private void checkOut(){
        displayHeader("CHECKOUT");
        currentOrder.getItems().stream().forEach(item -> {
            System.out.println(item.getDescription());
            System.out.printf("Total Kabob Prices: $%.2f%n", item.getPrice());
            System.out.println("-".repeat(40));
        });
        System.out.printf("Current Total: $%.2f%n", currentOrder.getTotal());
        System.out.println("-".repeat(40));
        System.out.println("=".repeat(42));
        String answer = yesOrNoWhileLoop("Confirm your order? (Y/N): ");
        if(answer.equalsIgnoreCase("Y")){
            Receipt receipt = new Receipt(currentOrder);
            receipt.receiptPrinter();
            ReceiptFileManger.ReceiptSaver(receipt);
        }else{
            System.out.println("Order not Completed.");
            System.out.println("Returning to Order Menu...");
        }
    }

    private  void signatureMeals(){
        displayHeader("SIGNATURE MEALS");

        System.out.println("[1] Chicken Kabob Special");
        System.out.println("[2] Chapli Kabob Special");
        System.out.println("[3] Lamb Kabob Special");
        System.out.println("[0] Back");

        int choice = readInt("Choose a signature meal: ", 0, 3);
        SignatureItem item = null;
        switch (choice) {
            case 1:
                item = SignatureMenu.chickenSpecial();
                break;
            case 2:
                item = SignatureMenu.chapliSpecial();
                break;
            case 3:
                item = SignatureMenu.lambSpecial();
                break;
            case 0:
                return;
        }
        System.out.println("Selected: "+item.getSignatureName());
        System.out.println(item.getDescription());

        String answer = yesOrNoWhileLoop("Would you like to customize this meal? (Y/N): ");

        //if (answer.equalsIgnoreCase("Y")) {customizeSignatureMeal(item);}
        currentOrder.addItem(item);
        System.out.println("\n" + item.getSignatureName() + " added to your order!");
    }

    private String yesOrNoWhileLoop(String message){
        while(true){
            System.out.print("\n" + message);
            String answer = scanner.nextLine().trim();
            if(answer.equalsIgnoreCase("Y")||answer.equalsIgnoreCase("N")){
                return answer;
            }
            System.out.println("Invalid choice, Please Enter Y or N.");
        }
    }
    private int readInt(String message, int min, int max){
        while (true){
            try {
                System.out.print(message);
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if(choice >= min && choice <=max){
                    return choice;
                }
                System.out.println("Please enter a number between "+ min +" and " +max);
            }catch (NumberFormatException ex){
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    private void displayHeader(String title){
        System.out.println("\n" + "=".repeat(42));
        System.out.println(" ".repeat((42 - title.length()) / 2) + title);
        System.out.println("=".repeat(42));
    }
}
