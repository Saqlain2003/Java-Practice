package Arrays;

public class MaximumProductSubarray {
    // Question: Given an array arr[] consisting of positive, negative, and zero values, find the maximum product that can be obtained from any contiguous subarray of arr[].

    // Method 1: Brute Force Approach - O(n^2) Time and O(1) Space
    // The idea is to consider all possible contiguous subarrays and calculate their products. We can   keep track of the maximum product encountered so far and return it at the end.

    // Method 2: Track of Min and Max - O(n) Time and O(1) Space
    // The main idea is to traverse the array while keeping track of both the maximum and minimum product ending at each index. A zero resets the product since any subarray containing it has product zero, while a negative number can turn a minimum product into a maximum one. By maintaining both values, we can correctly compute the maximum product subarray in a single pass.

    public static int max(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static int min(int a, int b, int c) {
        return Math.min(a, Math.min(b, c));
    }

    public static int maxProductByMinMax(int[] arr) {
        int currMin = arr[0];
        int currMax = arr[0];
        int maxProd = arr[0];

        for(int i=1; i< arr.length; i++) {
            int temp = max(arr[i], currMax*arr[i], currMin*arr[i]);

            currMin = min(arr[i], currMax*arr[i], currMin*arr[i]);
            currMax = temp;

            maxProd = Math.max(maxProd, currMax);
        }
        return maxProd;
    }

    // Method 3: By Traversing in Both Directions - O(n) Time and O(1) Space
    // We keep a running product while traversing the array and reset it to 1 whenever we encounter 0. The issue occurs when there is an odd number of negative elements, making the product negative. Since the subarray must be contiguous, we can only exclude the first or last negative element. Traversing from both the start and the end allows us to handle both cases and find the maximum product subarray.

    public static int maxProductByTwoTraversals(int[] arr) {
        int maxProd = Integer.MIN_VALUE;
        int leftToRight = 1;
        int rightToLeft = 1;

        for(int i=0; i<arr.length; i++) {
            if(leftToRight == 0) {
                leftToRight = 1;
            }
            if(rightToLeft == 0) {
                rightToLeft = 1;
            }
            
            leftToRight *= arr[i];

            int j = arr.length - i - 1;
            rightToLeft *= arr[j];

            maxProd = max(maxProd, rightToLeft, leftToRight);
        }
        return maxProd;
    }

    public static void main(String[] args) {
        int[] arr = { -2, 6, -3, -10, 0, 2 };
        System.out.println(maxProductByMinMax(arr));
        System.out.println(maxProductByTwoTraversals(arr));
    }
}
