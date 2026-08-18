package PrefixSumProblem;

public class LeetCode3354 {
    // Method 1 : O(N^2.M) where N is length of array and M is max value in array
    // private boolean isValid(int[] nums, int i, int nonZeroes, int direction) {
    //     int[] arr = nums.clone();
    //     int curr = i;
    //     while(curr >= 0 && curr < nums.length && nonZeroes > 0) {
            
    //         if(arr[curr] > 0) {
    //             arr[curr]--;
    //             direction *= -1;
    //         }
    //         if(arr[curr] == 0) {
    //             nonZeroes--;
    //         }

    //         curr += direction;
    //     }
    //     return nonZeroes == 0;
    // }

    // public int countValidSelections(int[] nums) {
    //     int count = 0;
    //     int nonZeroes = 0;
    //     for(int num : nums) {
    //         if(num > 0) {
    //             nonZeroes++;
    //         }
    //     }
    //     for(int i =0; i < nums.length; i++) {
    //         if(nums[i] == 0) {
    //             if(isValid(nums, i , nonZeroes, -1)) {
    //                 count++;
    //             }
    //             if(isValid(nums, i , nonZeroes, 1)) {
    //                 count++;
    //             }
    //         }
    //     }
    //     return count;
    // }

    // Method 2 : O(N)
    public int countValidSelections(int[] nums) {
        int sum = 0;
        int ans =0;
        for(int num : nums) {
            sum += num;
        }
        int leftSum = 0;
        int rightSum = sum;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                if(leftSum - rightSum >= 0 && leftSum - rightSum <= 1 ) {
                    ans++;
                }
                if(rightSum - leftSum >= 0 && rightSum - leftSum <= 1) {
                    ans++;
                }
            } else {
                leftSum += nums[i];
                rightSum -= nums[i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        LeetCode3354 solution = new LeetCode3354();
        int[] nums = {2,1,0,1,0,2};
        int result = solution.countValidSelections(nums);
        System.out.println(result);
    }
}
