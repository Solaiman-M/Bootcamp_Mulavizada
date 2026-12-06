package org.example.KabobClassItems;

import java.math.BigDecimal;

public enum PremiumAddOn {
    EXTRA_CHICKEN_KABOB("Extra Chicken Kabob", "3.50"),
    EXTRA_BEEF_kABOB("Extra Beef Kabob", "4.00"),
    EXTRA_LAMB_KABOB("Extra Lamb Kabob", "4.50"),
    EXTRA_CHAPLI_kABOB("Extra Chapli Kabob", "3.50"),
    EXTRA_WHITE_RICE("Extra White Rice", "2.50"),
    EXTRA_QABILI_PALAW("Extra Qabili Palaw", "3.50");
    private String displayName;
    private BigDecimal price;

    PremiumAddOn(String displayName, String price) {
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
