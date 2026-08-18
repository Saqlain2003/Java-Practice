package PrefixSumProblem;

import java.util.List;

public class LeetCode2848 {
    public int numberOfPoints(List<List<Integer>> nums) {
        int[] line = new int[102];
        int points_on_line = 0;
        for(int i = 0; i < nums.size(); i++) {
            int start = nums.get(i).get(0);
            int end = nums.get(i).get(1);

            line[start] +=1;

            if(end <= 100) {
                line[end + 1] -=1;
            }   
        }

        for(int i = 1; i<102; i++) {
            line[i] += line[i-1];
            if(line[i] != 0) {
                points_on_line++;
            }
        }

        return points_on_line;
    }

    public static void main(String[] args) {
        LeetCode2848 solution = new LeetCode2848();
        List<List<Integer>> nums = List.of(
            List.of(1,3),
            List.of(2,5),
            List.of(6,9)
        );
        int result = solution.numberOfPoints(nums);
        System.out.println(result); // Expected output: 9
    }
}

