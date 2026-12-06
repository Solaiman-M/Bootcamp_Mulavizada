package org.example.DrinkClassItems;

import org.example.InterfaceClass.MealSize;

import java.math.BigDecimal;

public enum DrinkType {
    SODA("Soda", "1.99", "2.49", "2.99"),
    DOOGH("Doogh", "2.49", "2.99", "3.49"),
    JUICE("Juice", "2.49", "2.99", "3.49"),
    WATER("Water", "1.50", "2.00", "2.50");


    private String displayName;
    private BigDecimal smallPrice;
    private BigDecimal mediumPrice;
    private BigDecimal largePrice;

    DrinkType(String displayName, String smallPrice, String mediumPrice, String largePrice) {
        this.displayName = displayName;
        this.smallPrice = new BigDecimal(smallPrice);
        this.mediumPrice = new BigDecimal(mediumPrice);
        this.largePrice = new BigDecimal(largePrice);
    }
    public BigDecimal getPrice(MealSize size){
        if(size == MealSize.SMALL){
            return smallPrice;
        }else if(size == MealSize.MEDIUM){
            return mediumPrice;
        }else{
            return largePrice;
        }
    }
    public String getDisplayName(){
        return displayName;
    }
}
