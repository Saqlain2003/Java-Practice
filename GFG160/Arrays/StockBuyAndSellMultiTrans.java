package Arrays;

public class StockBuyAndSellMultiTrans {

    // Quesion : Given an array of prices where prices[i] is the price of a given stock on the ith day, find the maximum profit you can achieve. You may complete as many transactions as you like (i.e., buy one and sell one share of the stock multiple times). Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).

    // Method 1: [Naive Approach] By Trying All Possibility - O(2^n) Time and O(n) Space
    // The idea is to use recursion to simulate all choices of buying and selling. For each day, you can either skip it or buy on that day. If you buy at day i, then you try all possible selling days j > i where price[j] > price[i].

    //Method 2: [Better Approach] - Local Minima and Maxima - O(n) Time and O(1) Space
    // The idea is to find all local minima and maxima. A local minima is a day where the price is less than the next day's price, and a local maxima is a day where the price is greater than the next day's price. You can buy at each local minima and sell at the next local maxima.

    public static int maxProfitByLocalMinMax(int[] prices) {
        int n = prices.length;
        int profit = 0;
        int lMin = prices[0];
        int lMax = prices[0];

        int i=0;
        while(i < n-1) {
            //Find Local Minima
            while (i < n-1 && prices[i] >= prices[i+1]) {
                i++;
            }
            lMin = prices[i];

            //Find Local Maxima
            while(i < n-1 && prices[i] <= prices[i+1]) {
                i++;
            } 
            lMax = prices[i];
            profit += lMax - lMin;
        }
        
        return profit;
    }

    //Method 3: [Optimal Approach] -By Accumulating Profit- O(n) Time and O(1) Space
    // The idea is that profit only comes when prices rise. If the price goes up from one day to the next, we can think of it as buying yesterday and selling today. Instead of waiting for the exact bottom and top, we simply grab every small upward move. Adding these small gains together is the same as if we had bought at each valley and sold at each peak because every rise between them gets counted.

    public static int maxProfitByAccumulating(int[] prices) {
        int n = prices.length;
        int profit =0;

        for(int i=1; i<n; i++) {
            if(prices[i] > prices[i-1]) {
                profit += prices[i] - prices[i-1];
            }
        } 
        return profit;
    }

    public static void main(String[] args) {
        //int prices[] = {7,1,5,3,6,4};
        int prices[] = {80,40,100};
        System.out.println(maxProfitByLocalMinMax(prices));
        System.out.println(maxProfitByAccumulating(prices));
    }
}