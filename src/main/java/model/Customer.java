package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    private int id;
    private String name;
    private String phone;
    private String email;

    public String getName() {
        return null;
    }

    public String getPhone() {
        return null;
    }

    public String getEmail() {
        return null;
    }

    public void setId(int anInt) {

    }

    public int getId() {
        return 0;
    }

    public void setName(String name) {

    }

    public void setPhone(String phone) {

    }

    public void setEmail(String email) {

    }
}

