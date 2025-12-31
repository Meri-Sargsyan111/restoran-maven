package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {

    private int id;
    private Order order;
    private Dish dish;
    private int quantity;
    private double price;

    public Dish getOrder() {
        return null;
    }

    public Dish getDish() {
        return null;
    }

    public int getQuantity() {
        return 0;
    }

    public double getPrice() {
        return 0;
    }

    public void setId(int anInt) {

    }
}

