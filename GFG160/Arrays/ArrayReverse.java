package Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;

public class ArrayReverse {
    //Question: Given an array of integers, reverse the array in place.

    //Method 1: Noob Method - Create a new array and copy the elements in reverse order. Time Complexity: O(n)

    //Method 2: Two Pointer - Use two pointers, one at the beginning and one at the end of the array, and swap the elements until the pointers meet. Time Complexity: O(n)
    public static int[] reverseArrayTwoPointer(int[] arr) { 
        int j = arr.length -1; 

        for(int i=0; i<arr.length/2; i++) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        return arr;
    }

    //Method 3: One Pass - Use a single pointer to iterate through the array and swap the elements with the corresponding elements from the end of the array. Time Complexity: O(n)
    public static int[] reverseArrayOnePass(int[] arr) {

        for(int i=0; i<arr.length/2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
        return arr;
    }

    //Method 4: Inbuilt Method - Use the built-in method to reverse the array. Time Complexity: O(n)
    public static void reverseInbuilt(List<Integer> arr) {
        Collections.reverse(arr);
    }

    //Reverse Array from index m to n
    public static int[] reverseArrayInRange(int[] arr, int m, int n) {
        int mid = m+(n-m) / 2;

        for(int i=m; i<=mid; i++) {
            int temp = arr[i];
            arr[i] = arr[(m+n) - i];
            arr[(m+n) - i] = temp;
        }
        return arr;
    }

     public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(reverseArrayTwoPointer(arr))); // Expected output: [5, 4, 3, 2, 1]

        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(reverseArrayOnePass(arr2))); // Expected output: [5, 4, 3, 2, 1]

        List<Integer> arr3 = Arrays.asList(1, 2, 3, 4, 5);
        reverseInbuilt(arr3);
        System.out.println(arr3); // Expected output: [5, 4, 3, 2, 1]
     }

}
