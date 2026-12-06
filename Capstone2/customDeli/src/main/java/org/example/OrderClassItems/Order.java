package org.example.OrderClassItems;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    public LocalDateTime orderDate;
    private List<OrderTaker> items = new ArrayList<>();
    public Order(){
        orderDate = LocalDateTime.now();
    }

    public void addItem(OrderTaker item){ items.add(item); }
    public void removeItem(OrderTaker item){ items.remove(item); }
    public List<OrderTaker> getItems(){ return items; }
    public LocalDateTime getOrderDate(){ return orderDate; }
    public boolean isEmpty(){ return items.isEmpty(); }
    public void clearOrder(){ items.clear(); }

    public BigDecimal getTotal(){
        BigDecimal total = BigDecimal.ZERO;
        for (OrderTaker item : items){
            total = total.add(item.getPrice());
        }
        return total;
    }

}
