class Cashier {
    int n, discount, customers = 0;
    vector<int> products, prices;
public:
    Cashier(int n, int discount, vector<int>& products, vector<int>& prices)
        : n(n), discount(discount), products(products), prices(prices) {}

    double getBill(vector<int> product, vector<int> amount) {
        customers++;
        long long bill = 0;

        for (int i = 0; i < product.size(); i++) {
            for (int j = 0; j < products.size(); j++) {
                if (products[j] == product[i]) {
                    bill += (long long) prices[j] * amount[i];
                    break;
                }
            }
        }

        if (customers % n == 0)
            return bill * (100 - discount) / 100.0;
        return bill;
    }
};