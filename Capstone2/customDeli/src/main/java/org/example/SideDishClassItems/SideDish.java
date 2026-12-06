package org.example.SideDishClassItems;

import org.example.OrderClassItems.OrderTaker;

import java.math.BigDecimal;

public class SideDish implements OrderTaker {
    private SideType sideType;

    public SideDish(SideType sideType) {
        this.sideType = sideType;
    }

    public SideType getSideType() {
        return sideType;
    }

    @Override
    public String getDescription() {return sideType.getDisplayName();}

    @Override
    public BigDecimal getPrice() {
        return sideType.getPrice();
    }
}
