package Arrays;

public class MaxCircularSubarraySum {
    // Question: Given a circular array arr[], find the maximum sum of any non-empty subarray. A circular array allows wrapping from the end back to the beginning.
    //Note: A subarray may wrap around the end and continue from the beginning, forming a circular segment.

    //Method 1: [Better Approach] Using Prefix and Suffix Sum – O(n) Time and O(n) Space
    // In a circular array, the maximum subarray sum can be either the maximum normal sum, which is the highest sum of a non-circular array, or the maximum circular sum, which includes elements from both the start and the end of the array. The normal sum can be efficiently calculated using Kadane's algorithm. And, the circular sum is calculated by combining prefix sum and suffix sum. 

    public static int maxSumByPrefixAndSuffix(int[] arr) {
        int n = arr.length;
        int suffixSum = arr[n-1];
        int[] maxSuffix = new int[n+1];
        maxSuffix[n-1] = arr[n-1];

        for (int i = n-2; i >= 0; i--) {
            suffixSum += arr[i];
            maxSuffix[i] = Math.max(suffixSum, maxSuffix[i+1]);
        }

        int currSum = 0;
        int prefix = 0;

        int normalSum = arr[0];
        int circularSum = arr[0];

        for(int i=0; i<n; i++) {
            currSum = Math.max(currSum + arr[i], arr[i]);
            normalSum = Math.max(normalSum, currSum);

            prefix += arr[i];
            circularSum = Math.max(circularSum, prefix + maxSuffix[i+1]);
        }
        return Math.max(normalSum, circularSum);
    }

    // Method 2: This approach is similar to the previous one, but the key difference is that we're using Kadane's algorithm to find the circular subarray sum as well. The maximum sum of a circular subarray can be defined as the total sum of the array minus the sum of a subarray in the middle. So, to maximize the circular subarray sum, we need to minimize the subarray sum. 

    public static int maxCircularSumByKadane(int[] arr) {
        int currMaxSum = 0;
        int currMinSum = 0;
        int totalSum = 0;
        int maxSum = arr[0];
        int minSum = arr[0];

        for(int i=0; i<arr.length; i++) {
            currMaxSum = Math.max(currMaxSum + arr[i], arr[i]);
            maxSum = Math.max(maxSum, currMaxSum);

            currMinSum = Math.min(currMinSum + arr[i], arr[i]);
            minSum = Math.min(currMinSum, minSum);

            totalSum += arr[i];
        }

        int normalSum = maxSum;
        int circularSum = totalSum - minSum;

        if (totalSum == minSum) {
            return normalSum;
        }
        return Math.max(normalSum, circularSum);
    }

    public static void main(String[] args) {
        int arr[] = {8, -8, 9, -9, 10, -11, 12};
        System.out.println(maxSumByPrefixAndSuffix(arr));
        System.out.println(maxCircularSumByKadane(arr));

    }
}
