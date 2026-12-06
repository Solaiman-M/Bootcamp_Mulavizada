package org.example.KabobClassItems;

import org.example.InterfaceClass.MealSize;
import org.example.OrderClassItems.OrderTaker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Kabob implements OrderTaker {
    private KabobType kabobType;
    private MealSize mealSize;
    private RiceType riceType;
    private List<RegularAddOn> regularAddOns = new ArrayList<>();
    private List<SauceType> sauceTypes = new ArrayList<>();
    private List<PremiumAddOnItem> premiumAddOns = new ArrayList<>();

    public Kabob(KabobType kabobType, MealSize mealSize, RiceType riceType) {
        this.kabobType = kabobType;
        this.mealSize = mealSize;
        this.riceType = riceType;

    }

    public KabobType getKabobType() {
        return kabobType;
    }
    public MealSize getMealSize() {
        return mealSize;
    }
    public RiceType getRiceType() {
        return riceType;
    }

    public void addRegularAddon(RegularAddOn addOn){
        regularAddOns.add(addOn);
    }
    public void addSauce(SauceType sauce){
        sauceTypes.add(sauce);
    }
    public void addPremiumAddOn(PremiumAddOnItem addOn){
        premiumAddOns.add(addOn);
    }
    public void removeRegularAddon(RegularAddOn addOn){ regularAddOns.remove(addOn); }
    public void removeSauce(SauceType sauce){ sauceTypes.remove(sauce); }

    @Override
    public String getDescription() {
        String description = mealSize + " " + kabobType.getDisplayName()+ "\nRice" + riceType.getDisplayName();

        description += "\nRegular Add-ons: ";
        if (regularAddOns.isEmpty()) {
            description += "None";
        } else {
            for (int i = 0; i < regularAddOns.size(); i++) {
                description += regularAddOns.get(i).getDisplayName();
                if (i < regularAddOns.size() - 1) {description += ", ";}
            }
        }

        description += "\nSauces: ";

        if (sauceTypes.isEmpty()) {
            description += "None";
        } else {
            for (int i = 0; i < sauceTypes.size(); i++) {
                description += sauceTypes.get(i).getDisplayName();
                if (i < sauceTypes.size() - 1) {description += ", ";}
            }
        }

        description += "\nPremium Add-ons: ";
        if (premiumAddOns.isEmpty()) {
            description += "None";
        } else {
            for (int i = 0; i < premiumAddOns.size(); i++) {
                description += premiumAddOns.get(i).getDescription();
                if (i < premiumAddOns.size() - 1) {description += ", ";}
            }
        }
        return description;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = kabobType.getPrice(mealSize);
        for(PremiumAddOnItem addOn : premiumAddOns){
            total = total.add(addOn.getTotalPrice());
        }
        return total;
    }

}
