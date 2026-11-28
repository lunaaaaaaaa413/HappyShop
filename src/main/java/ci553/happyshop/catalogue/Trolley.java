package ci553.happyshop.catalogue;

import java.util.ArrayList;

public class Trolley {

    private ArrayList<Product> products = new ArrayList<>();
    /***
     * Used by the trolley class to track the quantities of the item at the same
     * index in the products array. quantities.get(products.indexOf(product))
     * will return the quantity of a given product in the user's trolley
     */
    private ArrayList<Integer> quantities = new ArrayList<Integer>();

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
