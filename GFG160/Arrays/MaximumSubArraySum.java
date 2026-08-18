package Arrays;

public class MaximumSubArraySum {
    // Question: Given an integer array arr[], find the subarray (containing at least one element) which has the maximum possible sum, and return that sum.
    // Note: A subarray is a continuous part of an array.

    // Method 1: Brute Force Approach - O(n^2) Time and O(1) Space
    // The idea is to consider all possible subarrays and calculate their sums. We can keep track of the maximum sum encountered so far and return it at the end.

    // Method 2: Kadane's Algorithm - O(n) Time and O(1) Space

    // 1st Way
    //     To calculate the maximum sum of subarray ending at current element, say maxEnding, we can use the maximum sum ending at the previous element.

    // So for any element, we have two choices:

    // Choice 1: Extend the maximum sum subarray ending at the previous element by adding the current element to it. If the maximum subarray sum ending at the previous index is positive, then it is always better to extend the subarray.

    // Choice 2: Start a new subarray starting from the current element. If the maximum subarray sum ending at the previous index is negative, it is always better to start a new subarray from the current element.

    // This means that maxEnding at index i = max(maxEnding at index (i - 1) + arr[i], arr[i]) and the maximum value of maxEnding at any index will be our answer.

    public static int KadaneAlgo1(int[] arr) {
        int maxSum = arr[0];
        int res = arr[0];

        for(int i=1; i<arr.length; i++ ) {
            maxSum = Math.max(maxSum + arr[i], arr[i]);
            res = Math.max(res, maxSum);
        }
        return res;
    }

    // 2nd Way :- At every element:

                //1. Add the current element.
                //2. Update the answer.
                //3. If the running sum becomes negative, throw it away because it can only hurt future sums.
    
    public static int KadaneAlgo2(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for(int i=0; i<arr.length; i++) {
            currSum += arr[i];
            maxSum = Math.max(maxSum, currSum);

            if(currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(KadaneAlgo1(arr));
        System.out.println(KadaneAlgo2(arr));
    }
}
