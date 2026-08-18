package PrefixSumProblem;

import java.util.Scanner;

public class RangeSum {
    private static int[] prefixSum;

    public static void NumArray(int[] arr) {
        //Create Prefix Sum array of size N+1;
        prefixSum = new int[arr.length + 1];

        //Populate prefix sum array
        for(int i = 0; i<arr.length; i++) {
            //prefixSum[i+1] stores the sum upto i elements
            prefixSum[i+1] = prefixSum[i] + arr[i];
        }

        for(int i=0; i<prefixSum.length; i++) {
            System.out.print(prefixSum[i] + " ");
        }
    }

    public int sumRamge(int i, int j) {
        // Step 2: O(1) calculation using the formula: P[j+1] - P[i]
        return prefixSum[j+1] - prefixSum[i];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        NumArray(arr);
        RangeSum rangeSum = new RangeSum();
        int q = sc.nextInt();
        for (int k=0; k<q; k++) {
            int i = sc.nextInt();
            int j = sc.nextInt();
            System.out.print(rangeSum.sumRamge(i, j) + " ");
        }
        
        System.out.println();
        sc.close();
    }
}
