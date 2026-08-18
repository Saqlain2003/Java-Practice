package Arrays;
import java.util.Arrays;

public class MoveZeroesToEnd {
    //Question: Given an array of integers, move all the zeroes to the end of the array while maintaining the relative order of the non-zero elements.
    
    //Method 1: Noob Method - Create a new array and copy all the non-zero elements to it, then fill the remaining elements with zeroes. Time Complexity: O(n)

    //Method 2: Two Pointer - Use two pointers, one to iterate through the array and the other to keep track of the position of the next non-zero element. Time Complexity: O(n)
    public static int[] moveZeroes(int[] arr) {
        int j = 0;

        for(int i=0; i<arr.length; i++) {
            if (arr[i] !=0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        System.out.println(Arrays.toString(moveZeroes(arr))); // Expected output: [1, 3, 12, 0, 0]
    }
}