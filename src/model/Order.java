package model;

import java.util.*;

public class Order {
    public int orderId;
    public int userId;
    public Map<Integer, Integer> items;
    public double total;
    public OrderStatus status;

    public Order(int id, int userId, Map<Integer, Integer> items, double total) {
        this.orderId = id;
        this.userId = userId;
        this.items = items;
        this.total = total;
        this.status = OrderStatus.CREATED;
    }
}