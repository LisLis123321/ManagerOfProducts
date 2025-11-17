package manager;

import org.example.Book;
import org.example.Products;
import org.example.Smartphone;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.ProductRepository;

import java.beans.PropertyDescriptor;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductManagerTest {

    @Mock
    private ProductRepository repository;


    @InjectMocks
    private ProductManager manager;
    private Products first = new Book(1, "Оно", 100, "Кинг");
    private Products second = new Smartphone(1, "Samsung", 10000, "Китай");
    private Products third = new Book(2, "Валя", 1020, "Люся");
    private Products fourth = new Smartphone(2, "Хуавей", 100230, "Китай");

    @Test
    void searchByBookName() {
        manager.add(first);
        Products[] expected = repository.findAll();
        Products[] actual = manager.searchBy("Оно");
        assertArrayEquals(expected,actual);
    }

    @Test
    void searchBySmartphoneName() {
        manager.add(second);
        Products[] expected = repository.findAll();
        Products[] actual = manager.searchBy("Samsung");
        assertArrayEquals(expected,actual);
    }

}