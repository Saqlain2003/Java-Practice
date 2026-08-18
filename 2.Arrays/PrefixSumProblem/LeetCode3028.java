package PrefixSumProblem;

public class LeetCode3028 {
    public int returnToBoundaryCount(int[] nums) {
        int[] unit = new int[nums.length + 1];
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            unit[i+1] = unit[i] + nums[i];
            if(unit[i+1] == 0) {
                count++;
            }
            System.out.println(unit[i+1]);
        }
        return count;
    }

    public static void main(String[] args) {
        LeetCode3028 solution = new LeetCode3028();
        int[] nums = {2,3,-5};
        int result = solution.returnToBoundaryCount(nums);
        System.out.println(result);
    }
}
