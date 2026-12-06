package org.example.KabobClassItems;

public enum RiceType {
    WHITE_RICE ("White Rice"),
    AFGHAN_QABILI_PALAW("Afghan Qabili Palaw");
    private String displayName;

    RiceType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
