package Arrays;
import java.util.Arrays;

public class SecondLargest {
    //Question : Find the Second largest element in an array.

    //Method 1: Noob Method - Sort the array and return the second last element. Time Complexity: O(nlogn)
    public static int secondlargestBySorting(int[] arr) {
        if(arr.length < 2) {
            return -1;
        }

        Arrays.sort(arr);

        for(int i=arr.length-2; i>=0; i--) {
            if(arr[i] != arr[arr.length-1]) {
                return arr[i];
            }
        }
        return -1;
    }

    //Method 2: Two Pass - Find the largest element in the first pass and then find the largest element that is smaller than the largest element in the second pass. Time Complexity: O(n)
    public static int secondLargestByTwoPass(int[] arr) {
        if(arr.length < 2) {
            return -1;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++) {
            if(arr[i] > largest) {
                largest = arr[i];
            }
        }

        for(int i=0; i<arr.length; i++) {
            if(arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }

    //Method 3: One Pass - Find the largest and second largest element in a single pass. Time Complexity: O(n)
    public static int secondLargestByOnePass(int[] arr) {
        if(arr.length < 2) {
            return -1;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++) {
            if(arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
        }
        return secondLargest;
    }

    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 15};
        System.out.println(secondlargestBySorting(arr)); // Expected output: 15
        System.out.println(secondLargestByTwoPass(arr)); // Expected output: 15
        System.out.println(secondLargestByOnePass(arr)); // Expected output: 15
    }
}
