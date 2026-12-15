package phase1;

public class BestTimeToBuyAndSellStock {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit= 0;

        for(int i = 0; i<prices.length; i++) {
            if(prices[i]<minPrice){
                minPrice = prices[i];
            } else{
                int profit = prices[i] - minPrice;
                if(profit > maxProfit){
                    maxProfit = profit;
                }
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int[][] tests = {
            {7, 1, 5, 3, 6, 4},
            {7, 6, 4, 3, 1},
            {3, 8, 1, 9},
            {5},
            {}
        };

        for (int[] test : tests) {
            System.out.println(maxProfit(test));
        }
    }
}