package main;

import model.*;
import service.*;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		ProductService ps = new ProductService();
		CartService cs = new CartService();
		OrderService os = new OrderService();
		FraudService fs = new FraudService();
		EventService es = new EventService();

		while (true) {

			System.out.println("""
					========= MENU =========
					1 Add Product
					2 View Products
					3 Add to Cart
					4 View Cart
					5 Place Order
					6 View Orders
					7 Cancel Order
					8 Low Stock
					9 View Logs
					10 Fraud Check
					11 Payment Test
					12 Coupon Test
					13 Event Trigger
					14 Clear Cart
					0 Exit
					========================
					""");

			int ch = sc.nextInt();

			switch (ch) {

			case 1:
				ps.addProduct(new Product(sc.nextInt(), sc.next(), sc.nextInt(), sc.nextDouble()));
				break;

			case 2:
				ps.viewProducts();
				break;

			case 3:
				cs.getCart(sc.nextInt()).addItem(sc.nextInt(), sc.nextInt());
				break;

			case 4:
				cs.getCart(sc.nextInt()).viewCart();
				break;

			case 5:
				int u = sc.nextInt();
				String coupon = sc.next();
				if (coupon.equals("NONE"))
					coupon = null;
				os.placeOrder(u, cs.getCart(u), ps, coupon);
				break;

			case 6:
				os.view();
				break;

			case 7:
				os.cancel(sc.nextInt(), ps);
				break;

			case 8:
				ps.lowStock();
				break;

			case 9:
				LogService.showLogs();
				break;

			case 10:
				System.out.println(fs.check(sc.nextInt()) ? "Fraud!" : "Safe");
				break;

			case 11:
				PaymentService.pay();
				break;

			case 12:
				System.out.println(CouponService.apply(sc.nextDouble(), sc.nextInt(), sc.next()));
				break;

			case 13:
				es.add("ORDER_CREATED");
				es.add("PAYMENT_SUCCESS");
				es.process();
				break;

			case 14:
				cs.getCart(sc.nextInt()).items.clear();
				System.out.println("Cart Cleared");
				break;

			case 0:
				System.out.println("Exiting program");
				return;
			}
		}
	}
}