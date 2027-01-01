package ci553.happyshop.catalogue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrolleyTest {

    @Test
    void addProduct() {

        //creates a trolley and product
        Trolley trolley = new Trolley();

        Product product = new Product(
                "0001", "toast", "0001.jpg", 1, 100);

        trolley.addProduct(product);

        assertEquals(1, trolley.getProducts().size());
    }

    @Test
    void sortsByProductId() {

        Trolley trolley = new Trolley();

        Product product2 = new Product("0002", "bread", "0002.jpg", 2, 100);
        Product product1 = new Product("0001", "toast", "0001.jpg", 1, 100);

        trolley.addProduct(product2);
        trolley.addProduct(product1);

        assertEquals("0001", trolley.getProducts().get(0).getProductId());
        assertEquals("0002", trolley.getProducts().get(1).getProductId());
    }

    @Test
    void removeProduct() {

        Trolley trolley = new Trolley();
        Product product = new Product("0001", "toast", "0001.jpg", 1, 100);

        trolley.addProduct(product);

        trolley.removeProduct("0001");

        assertTrue(trolley.getProducts().isEmpty());
    }

    @Test
    void clear() {

        Trolley trolley = new Trolley();

        Product product1 = new Product("0001", "toast", "0001.jpg", 1, 100);
        Product product2 = new Product("0002", "bread", "0002.jpg", 2, 100);

        trolley.addProduct(product1);
        trolley.addProduct(product2);

        trolley.clear();

        assertTrue(trolley.getProducts().isEmpty());
    }

    @Test
    void combineDuplicateProducts() {

        Trolley trolley = new Trolley();

        Product product1 = new Product("0001", "toast", "0001.jpg", 1, 100);
        product1.setOrderedQuantity(2);

        Product product2 = new Product("0001", "toast", "0001.jpg", 1, 100);
        product2.setOrderedQuantity(3);

        trolley.addProduct(product1);
        trolley.addProduct(product2);

        assertEquals(1, trolley.getProducts().size());
        assertEquals(5, trolley.getProducts().get(0).getOrderedQuantity());
    }
}