package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void shouldCastFromBaseClass() {
        Products products = new Book();
        if (products instanceof Book) {
            Book book = (Book) products;
        }
    }
    @Test
    void sholdNotCastFromDifferentClass() {
        Products products = new Smartphone("Китай");
        if (products instanceof Smartphone) {
            Book smart = (Book) products;
        }
    }

}