package ci553.happyshop.catalogue;

import java.util.ArrayList;
import java.util.Collections;

public class Trolley {

    private ArrayList<Product> products = new ArrayList<>();

    /**
     * Adds a product to the trolley
     * If the product already exists, its ordered quantity is increased
     * If not, a copy of the product is added and the trolley is sorted by its product ID
     * @param product is the product to add
     */

    public void addProduct(Product product) {

        //Creates a loop through the products that are in the trolley already.
        for (int i = 0; i < products.size(); i++) {

            Product existingProduct = products.get(i);

            //Checks to see if the product is already in the trolley
            if (existingProduct.getProductId().equals(product.getProductId())) {

                int newQuantity = existingProduct.getOrderedQuantity()
                        + product.getOrderedQuantity();

                existingProduct.setOrderedQuantity(newQuantity);

                return;
            }
        }

        //Creates a copy if the product isn't already in the trolley
        Product productCopy = new Product(
                product.getProductId(),
                product.getProductDescription(),
                product.getProductImageName(),
                product.getUnitPrice(),
                product.getOrderedQuantity(),
                product.getStockQuantity()
        );

        products.add(productCopy);

        //sorts the product IDs in the trolley to be in the correct order
        Collections.sort(products);
    }

    /**
     * This removes a product from the trolley using its product ID.
     * @param productId is the ID of the product to remove
     */

    public void removeProduct(String productId) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getProductId().equals(productId)) {
                products.remove(i);
                return;
            }
        }
    }
    public ArrayList<Product> getProducts() {
        return products;
    }

    public void clear() {
        products.clear();
    }
}
