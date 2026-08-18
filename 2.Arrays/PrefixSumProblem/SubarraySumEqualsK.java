package PrefixSumProblem;

import java.util.HashMap;

public class SubarraySumEqualsK {
    public static int subArraySum(int[] nums, int k) {
        int count = 0; 
        int currentSum = 0;

        HashMap<Integer, Integer> sumCounts = new HashMap<>();

        //Base Case
        sumCounts.put(0, 1);

        for (int num : nums) {
            currentSum += num;    // Update the current prefix sum

            // The target prefix sum we need to find is: currentSum - k
            int target = currentSum - k;

            // if the target sum has been seen before, add its count to the result
            if(sumCounts.containsKey(target)) {
                count += sumCounts.get(target);
            }

            //Add the current prefix sum to the map or increment its count
            sumCounts.put(currentSum, sumCounts.getOrDefault(currentSum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1,1,1};
        int k = 2;
        System.out.println(subArraySum(nums, k));
    }
}
