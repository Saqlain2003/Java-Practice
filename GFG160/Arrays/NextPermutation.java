package Arrays;
import java.util.Arrays;

public class NextPermutation {
    // Question: Given an array of integers arr[] representing a permutation (i.e., all elements are unique and arranged in some order), find the next lexicographically greater permutation by rearranging the elements of the array.
    // If such a permutation does not exist (i.e., the array is the last possible permutation), rearrange the elements to form the lowest possible order (i.e., sorted in ascending order).

    // Method 1: Brute Force - Generate all permutations of the array and find the next permutation. Time Complexity: O(n!*n) Space Complexity: O(n!*n)

    // Method 2: (Expected Solution) - Next Permutation Algorithm - This algorithm consists of 4 steps:
    // 1. Find the largest index k such that arr[k] < arr[k + 1]. If no such index exists, the permutation is the last permutation.
    // 2. Find the rightmost element greater than arr[k] to the right of k.
    // 3. Swap the value of arr[k] with that of arr[l].
    // 4. Reverse the sequence from arr[k + 1] to the end of the array.
    // Time Complexity: O(n) Space Complexity: O(1)

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int[] NextPermutationAlgo(int[] arr) {
        int k = -1;
        for(int i=arr.length -2; i>=0; i--) {
            if(arr[i] < arr[i+1]) {
                k = i;
                break;
            }
        }

        if(k == -1) {
            ArrayReverse.reverseArrayOnePass(arr);
            return arr;
        }

        int rightmostGreaterIndex = -1;
        for(int i=arr.length -1; i>k; i--) {
            if (arr[i] > arr[k]) {
                rightmostGreaterIndex = i;
                break;
            }
        }

        swap(arr, k, rightmostGreaterIndex);

        ArrayReverse.reverseArrayInRange(arr, k+1, arr.length -1);

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {2,4,1,7,5,0};
        System.out.println(Arrays.toString(NextPermutationAlgo(arr))); // Expected output: [2,4,1,7,5,0] -> [2,4,5,0,1,7]
    }
}
