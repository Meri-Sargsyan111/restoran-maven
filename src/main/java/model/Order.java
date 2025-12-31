package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private int id;
    private Customer customer;
    private LocalDateTime orderDate;
    private double totalPrice = 0;
    private Status status;

    public Dish getCustomer() {
        return null;
    }

    public double getTotalPrice() {
        return 0;
    }

    public <E extends Enum<E>> Enum<E> getStatus() {
        return null;
    }

    public void setId(int anInt) {

    }

    public void setCustomer(Customer customer) {

    }

    public void setOrderDate(LocalDateTime orderDate) {

    }

    public void setTotalPrice(double totalPrice) {

    }

    public void setStatus(Status status) {

    }
}


