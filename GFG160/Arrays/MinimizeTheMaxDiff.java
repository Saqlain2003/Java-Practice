package Arrays;

import java.util.Arrays;

public class MinimizeTheMaxDiff {
    //     Given an array arr[] representing the heights of towers and a positive integer k, we can modify each tower’s height exactly once by either adding k or subtracting k. After these modifications, find the minimum possible difference between the tallest and the shortest tower.

    // Note: It is compulsory to increase or decrease the height by k for each tower. After the operation, the resultant array should not contain any negative integers.

    // Method: By Sorting and Modifying the Heights - O(n log n) Time and O(1) Space
    // The idea is to sort the array and then modify the heights of the towers. We can either add k to the shorter towers or subtract k from the taller towers. We need to consider both cases and calculate the minimum difference.

    public static int minDifference(int[] arr, int k) {
        int n = arr.length;
        Arrays.sort(arr);
        int ans = arr[n-1] - arr[0];

        for(int i=1; i<n; i++) {
            if(arr[i] - k < 0) {
                continue;
            }

            int minH = Math.min(arr[0] + k, arr[i] - k );
            int maxH = Math.max(arr[i-1] + k, arr[n-1] - k);

            ans = Math.min(ans, maxH - minH);
        } 
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 8, 10};
        int k = 2;
        System.out.println(minDifference(arr, k));
    }
}
