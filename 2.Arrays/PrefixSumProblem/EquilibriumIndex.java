package PrefixSumProblem;

public class EquilibriumIndex {

    public static int pivotIndex(int[] nums) {
        int totalSum =0;
        for(int num: nums) {
            totalSum += num; //Calculate the total sum O(N)
        }

        int leftSum = 0;
        for(int i=0; i<nums.length; i++) {
            // Check condition before updating leftSum for the next index
            int rightSum = totalSum - leftSum - nums[i];

            if(leftSum == rightSum) {
                return i;    //Find the pivot index
            }
            //Update the leftSum for next iteration
            leftSum += nums[i];  
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1,7,3,6,5,6};
        System.out.println(pivotIndex(nums));
    }
}