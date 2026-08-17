public class StockBuySellMaxOneTransaction
{
    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        int minPrices = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length ; i++) {

            if (prices[i] < minPrices) {
                minPrices = prices[i];

            }

            int profit = prices[i] - minPrices;

            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        System.out.println("Maximum Profit = " + maxProfit);
    }
}
