package service;

public class CouponService {

	public static double apply(double total, int qty, String coupon) {

	    if (coupon == null) return total;

	    switch (coupon) {
	        case "SAVE10":
	            return total * 0.9;

	        case "FLAT200":
	            return total - 200;

	        default:
	            return total;
	    }
	}
}