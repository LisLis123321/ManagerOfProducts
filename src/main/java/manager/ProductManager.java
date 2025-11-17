package manager;

import org.example.Book;
import org.example.Products;
import org.example.Smartphone;
import repository.ProductRepository;

public class ProductManager {

    private ProductRepository repository;

    public ProductManager(ProductRepository repository) {
        this.repository = repository;
    }


    public Products[] searchBy(String text) {
        Products[] result = new Products[0];
        for (Products product : repository.findAll()) {
            if (matches(product, text)) {
                Products[] tmp = new Products[result.length + 1];
                // используйте System.arraycopy, чтобы скопировать всё из result в tmp
                tmp[tmp.length - 1] = product;
                result = tmp;
            }
        }
        return result;
    }


    public void add(Products item) {
        repository.save(item);
    }

    public boolean matches(Products product, String search) {
        if (product instanceof Book) { // если в параметре product лежит объект класса Book
            Book book = (Book) product; // положем его в переменную типа Book чтобы пользоваться методами класса Book
            if (book.getAuthor().contains(search)) { // проверим есть ли поисковое слово в данных об авторе
                return true;
            }
            if (book.getName().contains(search)) {
                return true;
            }
            return false;
        }
        if (product instanceof Smartphone) {
            Smartphone smartphone = (Smartphone) product;
            if (smartphone.getName().contains(search)) {
                return true;
            }
            return false;
        }

        return false;
    }

}
