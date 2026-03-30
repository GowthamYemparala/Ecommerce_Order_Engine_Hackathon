package service;

import model.Product;
import java.util.*;

public class ProductService {

    private Map<Integer, Product> products = new HashMap<>();

    public void addProduct(Product p) {
        if (products.containsKey(p.id)) {
            System.out.println("Duplicate product!");
            return;
        }
        products.put(p.id, p);
        System.out.println("Product added");
    }

    public Product getProduct(int id) {
        return products.get(id);
    }

    public void viewProducts() {
        for (Product p : products.values()) {
            System.out.println(p.id + " " + p.name + " Stock:" + p.stock + " Price:" + p.price);
        }
    }

    public void lowStock() {

        boolean found = false;

        for (Product p : products.values()) {

            // 🔹 Change this value for testing
            if (p.stock <= 8) {   // <-- CHANGE HERE

                System.out.println("Low stock: " + p.name + " Stock: " + p.stock);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock items");
        }
    }
}