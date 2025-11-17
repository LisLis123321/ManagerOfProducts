package org.example;

import lombok.Data;

@Data
public class Smartphone extends Products{

    private String manufacture;


    public Smartphone(int id, String name, int price, String manufacture) {
        super(id, name, price);
        this.manufacture = manufacture;
    }

    public Smartphone(String manufacture) {
        this.manufacture = manufacture;
    }

    public Smartphone(int id, String name, int price) {
        super(id, name, price);
    }

    public Smartphone() {
    }
}
