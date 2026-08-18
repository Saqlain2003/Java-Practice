package Arrays;

public class StockBuyAndSellOneTrans {
    //Question: Given an array of prices where prices[i] is the price of a given stock on the ith day, find the maximum profit you can achieve. You may complete at most one transaction (i.e., buy one and sell one share of the stock). Note: You may not sell a stock before you buy one.

    //Method 1: [Naive Approach] By Trying All Possibility - O(n^2) Time and O(1) Space
    // The idea is to use two nested loops to simulate all choices of buying and selling.   

    //Method 2: [Better Approach] - By Tracking Minimum Price - O(n) Time and O(1) Space
    // The idea is to keep track of the minimum price seen so far and calculate the profit if we sell on the current day. We update the maximum profit accordingly.

    public static int maxProfitOneTrans(int[] prices) {
        int minSoFar = prices[0];
        int profit = 0;
        int n = prices.length;

        for(int i=1; i<n; i++) {
            minSoFar = Math.min(minSoFar, prices[i]);

            profit = Math.max(profit, prices[i] - minSoFar);
        }
        return profit;
    }

    public static void main(String[] args) {
        int[] prices = {7,10,1,3,6,9,2};
        System.out.println(maxProfitOneTrans(prices));
    }
}
