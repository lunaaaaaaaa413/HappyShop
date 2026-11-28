package ci553.happyshop.catalogue;

import java.util.ArrayList;

public class Trolley {

    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<Integer>();

    /**
     * Approach 1 (simplest):
     * Modify addProduct() to handle merging and sorting directly.
     */
    public void addProduct(Product product) {
        if (products.contains(product)){
           quantities.set(products.indexOf(product), quantities.get(products.indexOf(product)) + 1);
        } else {
            products.add(product); // product is appended to the end of the trolley
            quantities.add(1);
        }
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void clear() {
        products.clear();
    }
}
