package org.example.KabobClassItems;

public enum RegularAddOn {
    TOMATO("Tomato"),
    LETTUCE("Lettuce"),
    CUCUMBER("Cucumber"),
    VEGETABLE_SALAD("Salad"),
    ONION("Onion");
    private String displayName;

    RegularAddOn(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
