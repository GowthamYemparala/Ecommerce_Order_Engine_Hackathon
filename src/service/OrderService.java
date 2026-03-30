package service;

import model.*;
import util.LockManager;
import java.util.*;

public class OrderService {

    private List<Order> orders = new ArrayList<>();
    private int id = 1;

    private FraudService fraud = new FraudService();
    private EventService events = new EventService();

    public void placeOrder(int userId, Cart cart, ProductService ps, String coupon) {

        if (cart.items.isEmpty()) {
            System.out.println("Cart empty");
            return;
        }

        if (fraud.check(userId)) {
            System.out.println("Fraud detected!");
            return;
        }

        double total = 0;
        int totalQty = 0;

        // LOCK + VALIDATE
        for (int pid : cart.items.keySet()) {

            if (!LockManager.lock(pid)) {
                System.out.println("Product locked!");
                return;
            }

            Product p = ps.getProduct(pid);
            int qty = cart.items.get(pid);

            if (p.stock < qty) {
                System.out.println("Stock insufficient");
                return;
            }

            total += p.price * qty;
            totalQty += qty;
        }

        total = CouponService.apply(total, totalQty, coupon);

        Order o = new Order(id++, userId, new HashMap<>(cart.items), total);
        orders.add(o);

        LogService.log("Order Created ID: " + o.orderId);

        // PAYMENT
        if (!PaymentService.pay()) {
            System.out.println("Payment Failed. Rolling back");

            for (int pid : cart.items.keySet()) {
                LockManager.unlock(pid);
            }

            o.status = OrderStatus.FAILED;
            return;
        }

        // SUCCESS
        for (int pid : cart.items.keySet()) {
            Product p = ps.getProduct(pid);
            p.stock -= cart.items.get(pid);
            LockManager.unlock(pid);
        }

        o.status = OrderStatus.PAID;

        events.add("ORDER_CREATED");
        events.add("PAYMENT_SUCCESS");
        events.process();

        cart.items.clear();
    }

    public void cancel(int orderId, ProductService ps) {

        boolean found = false;

        for (Order o : orders) {

            if (o.orderId == orderId) {
                found = true;

                if (o.status == OrderStatus.CANCELLED) {
                    System.out.println("Order already cancelled ❗");
                    return;
                }

                if (o.status != OrderStatus.PAID) {
                    System.out.println("Only PAID orders can be cancelled ❗");
                    return;
                }

                o.status = OrderStatus.CANCELLED;

                // restore stock
                for (int pid : o.items.keySet()) {
                    Product p = ps.getProduct(pid);
                    p.stock += o.items.get(pid);
                }

                System.out.println("Order Cancelled Successfully ✅");
                return;
            }
        }

        if (!found) {
            System.out.println("Order Not Found ❌");
        }
    }

    public void view() {
        for (Order o : orders) {
            System.out.println(o.orderId + " " + o.status + " Total:" + o.total);
        }
    }
}