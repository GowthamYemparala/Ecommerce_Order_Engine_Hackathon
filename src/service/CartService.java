package service;

import model.Cart;
import java.util.*;

public class CartService {

    private Map<Integer, Cart> carts = new HashMap<>();

    public Cart getCart(int userId) {
        carts.putIfAbsent(userId, new Cart(userId));
        return carts.get(userId);
    }
}