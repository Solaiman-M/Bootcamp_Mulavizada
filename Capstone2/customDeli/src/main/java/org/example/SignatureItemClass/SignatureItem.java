package org.example.SignatureItemClass;

import org.example.InterfaceClass.MealSize;
import org.example.KabobClassItems.Kabob;
import org.example.KabobClassItems.KabobType;
import org.example.KabobClassItems.RiceType;

public class SignatureItem extends Kabob {
    private String signatureName;
    public SignatureItem(String signatureName,KabobType kabobType, MealSize mealSize, RiceType riceType) {
        super(kabobType, mealSize, riceType);
        this.signatureName = signatureName;
    }

    public String getSignatureName() {
        return signatureName;
    }
}
