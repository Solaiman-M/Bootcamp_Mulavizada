package org.example.KabobClassItems;

public enum SauceType {
    GREEN_CHUTNEY("Green Chutney"),
    RED_HOT_CHUTNEY("Red Hot Chutney"),
    KETCHUP("Ketchup"),
    RANCH("Ranch"),
    BBQ("BBQ");

    private String displayName;

    SauceType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
