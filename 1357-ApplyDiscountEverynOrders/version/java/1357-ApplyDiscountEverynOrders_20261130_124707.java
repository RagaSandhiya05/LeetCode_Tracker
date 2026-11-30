// Last updated: 11/30/2026, 12:47:07 PM
1// Apply Discount Every n Orders
2class Cashier {
3    int n, discount, customers = 0;
4    Map<Integer, Integer> price = new HashMap<>();
5    public Cashier(int n, int discount, int[] products, int[] prices) {
6        this.n = n;
7        this.discount = discount;
8        for(int i = 0; i < products.length; i++)
9        price.put(products[i], prices[i]);
10    }
11    public double getBill(int[] product, int[] amount) {
12        customers++;
13        long bill = 0;
14        for(int i = 0; i < product.length; i++)
15            bill = bill + (long) price.get(product[i]) * amount[i];
16        if(customers % n == 0)
17            return bill * (100 - discount) / 100.0;
18        return bill;
19    }
20}
21
22/**
23 * Your Cashier object will be instantiated and called as such:
24 * Cashier obj = new Cashier(n, discount, products, prices);
25 * double param_1 = obj.getBill(product,amount);
26 */