package org.example;

import lombok.Data;

@Data
public class Book extends Products {


    private String author;

    public Book() {
        super();
    }

    public Book(String author) {
        this.author = author;
    }

    public Book(int id, String name, int price, String author) {
        super(id, name, price);
        this.author = author;
    }
}



