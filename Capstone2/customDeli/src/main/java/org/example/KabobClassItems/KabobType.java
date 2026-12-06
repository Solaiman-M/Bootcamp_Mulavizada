package org.example.KabobClassItems;

import org.example.InterfaceClass.MealSize;

import java.math.BigDecimal;

public enum KabobType {
    CHICKEN("Chicken Kabob", "9.99" ,"12.99" , "15.99"),
    BEEF("Beef Kabob", "10.99" ,"13.99" , "16.99"),
    LAMB("Lamb Kabob", "11.99" ,"14.99" , "17.99"),
    CHAPLI("Chapli Kabob", "9.99" ,"12.99" , "15.99"),
    TIKKA("Chicken Tikka Kabob","10.99" ,"13.99" , "15.99");

    private String displayName;
    private BigDecimal smallPrice;
    private BigDecimal mediumPrice;
    private BigDecimal largePrice;


    KabobType(String displayName, String smallPrice, String mediumPrice, String largePrice) {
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
