package model;

import java.util.*;

public class Cart {
    public int userId;
    public Map<Integer, Integer> items = new HashMap<>();

    public Cart(int userId) {
        this.userId = userId;
    }

    public void addItem(int pid, int qty) {
        items.put(pid, items.getOrDefault(pid, 0) + qty);
        System.out.println("Item added to cart");
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Cart empty");
            return;
        }

        for (int pid : items.keySet()) {
            System.out.println("Product: " + pid + " Qty: " + items.get(pid));
        }
    }
}