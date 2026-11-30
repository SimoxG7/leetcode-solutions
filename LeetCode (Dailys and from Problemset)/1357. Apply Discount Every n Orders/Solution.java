import java.util.HashMap;
import java.util.Map;

class Cashier {

	private final int n;
	private final int discount;
	private int counter;
	private final Map<Integer, Integer> productToPrice;

	public Cashier(int n, int discount, int[] products, int[] prices) {
		this.n = n;
		this.discount = discount;
		this.counter = 0;

		int totProducts = products.length;
		this.productToPrice = new HashMap<>(totProducts);
		for (int i = 0; i < totProducts; i++) {
			productToPrice.put(products[i], prices[i]);
		}
	}

	public double getBill(int[] product, int[] amount) {
		double sum = 0;
		for (int i = 0; i < product.length; i++) {
			int productId = product[i];
			sum += (double) amount[i] * productToPrice.get(productId);
		}

		if (++counter % n == 0)
			sum *= (1 - discount / 100.);

		return sum;
	}
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */