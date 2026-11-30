class Cashier {
    private final int n;
    private final double discountFactor;
    private final int[] priceMap;
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountFactor = (100.0 - discount) / 100.0;
        this.priceMap = new int[201];
        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
        this.count = 0;
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0.0;
        for (int i = 0; i < product.length; i++) {
            bill += priceMap[product[i]] * amount[i];
        }
        if (++count == n) {
            count = 0;
            bill *= discountFactor;
        }
        return bill;
    }
}