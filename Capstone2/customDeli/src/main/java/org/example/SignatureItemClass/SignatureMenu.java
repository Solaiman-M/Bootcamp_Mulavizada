package org.example.SignatureItemClass;

import org.example.InterfaceClass.MealSize;
import org.example.KabobClassItems.*;

public class SignatureMenu {

    public static SignatureItem chickenSpecial() {
        SignatureItem item = new SignatureItem("Chicken Kabob Special",KabobType.CHICKEN,
            MealSize.MEDIUM, RiceType.WHITE_RICE);

        item.addRegularAddon(RegularAddOn.TOMATO);
        item.addRegularAddon(RegularAddOn.ONION);
        item.addSauce(SauceType.GREEN_CHUTNEY);
        return item;
    }

    public static SignatureItem chapliSpecial(){
        SignatureItem item = new SignatureItem("Chicken Kabob Special",KabobType.CHAPLI,
                MealSize.MEDIUM, RiceType.AFGHAN_QABILI_PALAW);

        item.addRegularAddon(RegularAddOn.ONION);
        item.addSauce(SauceType.GREEN_CHUTNEY);
        return item;
    }
    public static SignatureItem lambSpecial(){
        SignatureItem item = new SignatureItem("Chicken Kabob Special", KabobType.LAMB,
                MealSize.LARGE, RiceType.WHITE_RICE);

        item.addRegularAddon(RegularAddOn.TOMATO);
        item.addSauce(SauceType.RED_HOT_CHUTNEY);

        return item;
    }
}
