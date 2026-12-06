package org.example.SideDishClassItems;

import java.math.BigDecimal;

public enum SideType {
    BOLANI("Afghan Bolani", "4.99"),
    FRIES("Fries", "3.99")
    //,BREAD("Afghan Naan","2.99")
    ;

    private String displayName;
    private BigDecimal price;

    SideType(String displayName, String price) {
        this.displayName = displayName;
        this.price = new BigDecimal(price);
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
