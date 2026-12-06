package org.example.DrinkClassItems;

import org.example.InterfaceClass.MealSize;
import org.example.OrderClassItems.OrderTaker;

import java.math.BigDecimal;

public class Drink implements OrderTaker {
    private DrinkType drinkType;
    private MealSize mealSize;

    public Drink(DrinkType drinkType, MealSize mealSize) {
        this.drinkType = drinkType;
        this.mealSize = mealSize;
    }

    public DrinkType getDrinkType() {
        return drinkType;
    }

    public MealSize getMealSize() {
        return mealSize;
    }

    @Override
    public String getDescription() {
        return mealSize + " "+ drinkType.getDisplayName();
    }

    @Override
    public BigDecimal getPrice() {
        return drinkType.getPrice(mealSize);
    }
}
