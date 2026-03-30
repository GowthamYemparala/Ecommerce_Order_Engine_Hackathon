package service;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {
    public Map<Integer, Integer> stock = new HashMap<>();

    public synchronized boolean reserve(int productId, int qty) {
        int available = stock.getOrDefault(productId, 0);
        if (available >= qty) {
            stock.put(productId, available - qty);
            return true;
        }
        return false;
    }

    public synchronized void release(int productId, int qty) {
        stock.put(productId, stock.getOrDefault(productId, 0) + qty);
    }

    public void setStock(int productId, int qty) {
        stock.put(productId, qty);
    }
}