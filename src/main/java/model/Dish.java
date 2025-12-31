package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dish {

    private int id;
    private String name;
    private Category category;
    private double price;
    private boolean available = true;

    public String getName() {
        return null;
    }

    public <E extends Enum<E>> Enum<E> getCategory() {
        return null;
    }

    public double getPrice() {
        return 0;
    }

    public boolean isAvailable() {
        return false;
    }

    public int getId() {
        return 0;
    }

    public void setId(int id) {

    }

    public void setName(String name) {

    }

    public void setCategory(Category category) {

    }

    public void setPrice(double price) {

    }

    public void setAvailable(boolean available) {

    }
}


