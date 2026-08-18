package Arrays;

import java.util.Arrays;

public class SmallestMissingNumber {
    // Question: Given an unsorted array arr[] of size n, find the smallest positive integer that is missing from the array. The array may contain duplicates and negative numbers as well.

    // Method 1: Noon-Optimal Approach - O(nlogn) Time and O(1) Space
    // The idea is to sort the array and then traverse it to find the smallest missing positive integer. We can ignore negative numbers and duplicates while checking for the missing number.

    public static int missingNumberBySorting(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);

        int smallestMissing = 1;
        for(int i=0; i<n; i++) {
            if (arr[i] == smallestMissing) {
                smallestMissing++;
            }
            else if(arr[i] > smallestMissing) {
                break;
            }
        }
        return smallestMissing;
    }

    // Method 2: Better Approach -Using visited array - O(n) Time and O(n) Space 
    //The idea is to create a visited array, to keep track of which numbers from the original array were present. For each positive number in the input array, we mark its corresponding position in the visited array. After that, we go through the visited array to find the first position that isn’t visited. The first unvisited index tells us the first missing positive number.
    //Note that we are marking numbers within the range from 1 to n only.

    public static int missingNumberByVisitedArray(int[] arr) {
        int n = arr.length;
        boolean[] visited = new boolean[n];

        for(int i=0; i<n; i++) {
            if(arr[i] > 0 && arr[i] <=n) {
                visited[arr[i] -1] = true;
            }
        }
        for(int i=0; i<n; i++) {
            if(!visited[i]) {
                return i+1;
            }
        }
        return n+1;
    }

    // Method 3: [Expected Approach] Using Cycle Sort - O(n) Time and O(1) Space
    // The idea is similar to Cycle Sort and move each element in the array to its correct position based on its value. So for each number, say x, such that 1 ≤ x ≤ n, is placed at the (x - 1)th index. 

    // Finally, iterate through the array and check if the numbers are in the expected indexes or not. The first place where the number doesn’t match its index gives us the first missing positive number. If all the numbers from 1 to n, are at their correct indexes, then the next number i.e., n + 1, is the smallest missing positive number. 

    public static int missingNumberByCycleSort(int[] arr) {
        int n = arr.length;

        for(int i=0; i<n; i++) {
            while(arr[i]>=1 && arr[i]<=n && arr[i] != arr[arr[i]-1]) {
                int temp = arr[i];
                arr[i] = arr[arr[i]-1];
                arr[temp - 1] = temp;
            }
        }

        for (int i = 1; i < n; i++) {
            if(i!=arr[i-1]) {
                return i;
            }
        }
        return n+1;
    }

    // Method 4:  By Negating Array Elements – O(n) Time and O(1) Space
    // The main idea of this approach is to first move all positive integers to the left side of the array. Then, for the left segment, it marks the presence of a number val (where 1 ≤ val ≤ k) by making the element at index (val - 1) negative. This marking helps identify which numbers are present. Finally, it scans the marked segment to find the first index that remains positive, indicating the smallest missing positive number. If all positions are marked, the missing number is k + 1.

    public static int missingNumberByNegating(int[] arr) {
        int n = arr.length;
        int pivotIdx = 0;

        for(int i=0; i<n; i++ ) {
            if(arr[i] > 0) {
                int temp = arr[i];
                arr[i] = arr[pivotIdx];
                arr[pivotIdx] = temp;
                pivotIdx++;
            }
        }

        for (int i = 0; i < pivotIdx; i++) {
            int val = Math.abs(arr[i]);
            if(val-1 < pivotIdx && arr[val-1] > 0) {
                arr[val-1] = -arr[val-1];
            }
        }
        for (int i = 0; i < pivotIdx; i++) {
            if(arr[i] > 0) {
                return i+1;
            }
        }
        return pivotIdx+1;
    }

    // Method 5: By Marking Indices – O(n) Time and O(1) Space
    // The idea is to first check if 1 is present in the array or not. If not, the answer is 1. Otherwise, replace all the numbers outside the range [1, n] to 1. Then, iterate over the array again and mark the occurrences of each number, say x by adding n to index x - 1. Lastly, iterate over the array again to find the missing element by searching for the first unmarked index.

    public static int missingNumberByMarkingIndices(int[] arr) {
        int n = arr.length;
        boolean isOnePresent = false;

        for(int i=0; i<n; i++) {
            if(arr[i] == 1) {
                isOnePresent = true;
                break;
            }
        }
        if(!isOnePresent) {
            return 1;
        }

        for(int i=0; i<n; i++) {
            if(arr[i] <= 0 || arr[i] > n) {
                arr[i] = 1;
            }
        }

        for(int i=0; i<n; i++) {
            arr[(arr[i]-1) % n] += n;
        }

        for(int i=0; i<n; i++) {
            if(arr[i] <= n) {
                return i+1;
            }
        }
        return n+1;
    }

    public static void main(String[] args) {
        int[] arr = {2, -3, 4, 1, 1, 7};
        System.out.println(missingNumberByCycleSort(Arrays.copyOf(arr, arr.length)));
        System.out.println(Arrays.toString(Arrays.copyOf(arr, arr.length)));
        System.out.println(missingNumberByNegating(Arrays.copyOf(arr, arr.length)));
        System.out.println(Arrays.toString(Arrays.copyOf(arr, arr.length)));
        System.out.println(missingNumberByMarkingIndices(Arrays.copyOf(arr, arr.length)));
    }
}
