package Arrays;

import java.util.Arrays;

public class RotateArrayByD {
    //Question: Given an array of integers arr[] of size n, the task is to rotate the array elements to the left by d positions.

    //Method 1: Naive Approach - Rotate the array one by one for d times. Time Complexity: O(n*d)

    //Method 2: Using Temporary Array - Create a temporary array to store the first d elements and then shift the remaining elements to the left. Finally, copy the temporary array to the end of the original array. Time Complexity: O(n) Space Complexity: O(d)

    //Method 3: Reverse the Array - Reverse the first d elements, then reverse the remaining n-d elements, and finally reverse the entire array. Time Complexity: O(n) Space Complexity: O(1)

    public static int[] rotateArrayByReverse(int[] arr, int d) {
        int n = arr.length;
        d = d%n; // Handle cases where d is greater than n

        ArrayReverse.reverseArrayInRange(arr, 0, d-1); // Reverse the first d elements
        ArrayReverse.reverseArrayInRange(arr, d, n-1); // Reverse the remaining n-d elements
        ArrayReverse.reverseArrayInRange(arr, 0, n-1); // Reverse the entire array
        return arr;
    }

    //Method 4: Juggling Algorithm - Divide the array into gcd(n, d) sets and rotate the elements within each set. Time Complexity: O(n) Space Complexity: O(1)
    private static int gcd(int a, int b) {
        if(b == 0) {
            return a;
        }
        return gcd(b, a%b);
    }
    public static int[] rotatearrayByJuggling(int[] arr, int d) {
        int n = arr.length;
        d %= n; // Handle cases where d is greater than n
        int gcd = gcd(n, d);

        for (int i = 0; i < gcd; i++) {
            int temp = arr[i];
            int j = i;

            while(true) {
                int k = j + d;
                if(k>=n) {
                    k = k - n;
                }
                if(k == i) {
                    break;
                }

                arr[j] = arr[k];
                j = k;
            }
            arr[j] = temp;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int d = 2;
        System.out.println(Arrays.toString(rotateArrayByReverse(arr, d))); // Expected output: [3, 4, 5, 6, 7, 1, 2]

        int[] arr2 = {1, 2, 3, 4, 5, 6, 7};
        System.out.println(Arrays.toString(rotatearrayByJuggling(arr2, d))); // Expected output: [3, 4, 5, 6, 7, 1, 2]
    }
}
