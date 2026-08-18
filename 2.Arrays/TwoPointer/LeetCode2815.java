package TwoPointer;

import java.util.HashMap;

public class LeetCode2815 {
    public int maxsum(int[] nums) {
        int[] temp = nums.clone();
        for(int i=0; i<nums.length; i++) {
            int currDig = 0;
            int maxDig = 0;
            while(temp[i]!=0) {
                currDig = temp[i]%10;
                if(currDig > maxDig) {
                    maxDig = currDig;
                }
                temp[i] /= 10;
            }
            temp[i] = maxDig;
        }
        int maxSum = -1;
        HashMap<Integer, Integer> occur = new HashMap<>();
        for(int i=0; i<nums.length; i++) {            
            int sum = 0;
            if(occur.containsKey(temp[i])) {
                int j = occur.get(temp[i]);
                sum = nums[i] + nums[j];
            }
            if(sum > maxSum) {
                maxSum = sum;
            }
            if(!occur.containsKey(temp[i])) {
                occur.put(temp[i], i);
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        LeetCode2815 sol = new LeetCode2815();
        int[] nums = {112, 113 , 411};
        System.out.println(sol.maxsum(nums)); // Expected output: 88
    }
}
