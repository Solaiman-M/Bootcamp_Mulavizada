package org.example.KabobClassItems;

import java.math.BigDecimal;

public class PremiumAddOnItem {
    private PremiumAddOn premiumAddOn;
    private int quantity;

    public PremiumAddOnItem(PremiumAddOn premiumAddOn, int quantity) {
        this.premiumAddOn = premiumAddOn;
        this.quantity = quantity;
    }
    public PremiumAddOn getPremiumAddOn() {
        return premiumAddOn;
    }
    public int getQuantity() { return quantity; }

    public BigDecimal getTotalPrice(){
        return premiumAddOn.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
    public String getDescription(){
        return quantity + " x " + premiumAddOn.getDisplayName();
    }
}
