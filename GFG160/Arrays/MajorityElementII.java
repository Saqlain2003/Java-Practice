package Arrays;

import java.util.ArrayList;
import java.util.List;

public class MajorityElementII {
    // Question: Given an integer array of size n, find all elements that appear more than ⌊ n/3 ⌋ times. The algorithm should run in linear time and use O(1) space.

    // Method 1: Brute Force - Count the frequency of each element using a hash map and return the elements that appear more than n/3 times. Time Complexity: O(n) Space Complexity: O(n)

    // Method 2: Boyer-Moore Voting Algorithm - This algorithm is an extension of the Boyer-Moore Majority Vote Algorithm. It maintains two candidate elements and their counts. The algorithm consists of two passes:
    // 1. First Pass: Identify potential candidates for majority elements.
    // 2. Second Pass: Verify the candidates by counting their occurrences in the array.
    // Time Complexity: O(n) Space Complexity: O(1)

    public static List<Integer> majorityElement(int[] arr) {
        int n = arr.length;
        int limit = Math.floorDiv(n, 3);

        int ele1 = -1 , ele2 = -1;
        int count1 = 0, count2 = 0;
        
        for(int ele : arr) {
            if (ele1 == ele) {
                count1++;
            }
            else if (ele2 == ele) {
                count2++;
            }
            else if (count1 == 0) {
                ele1 = ele;
                count1++;
            }
            else if (count2 == 0) {
                ele2 = ele;
                count2++;
            }
            else {
                count1--;
                count2--;
            }
        }
        List<Integer> res = new ArrayList<>();
        count1 = 0;
        count2 = 0;
        for(int i=0; i<n; i++) {
            if(arr[i] == ele1) {
                count1++;
            }
            else if(arr[i] == ele2) {
                count2++;
            }
        }
        if(count1 > limit) {
                res.add(ele1);
            }
        if(count2 > limit) {
            res.add(ele2);
        }
        if(res.size() == 2 && res.get(0) > res.get(1)) {
            int temp = res.get(0);
            res.set(0, res.get(1));
            res.set(1, temp);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {-5, 3, -5};
        System.out.println(majorityElement(arr)); // Expected output: [3]
    }
}