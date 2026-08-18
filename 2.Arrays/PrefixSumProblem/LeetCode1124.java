package PrefixSumProblem;
//import java.util.HashMap;
import java.util.Stack;

public class LeetCode1124 {
    public int LongestWPI(int[] hours) {
        // Method 1: using HashMap
        // int n = hours.length;
        // int maxLength = 0;
        // int currentSum = 0;
        // HashMap<Integer, Integer> firstOccurrence = new HashMap<>();

        // for(int i=0; i<n; i++) {
        //     int score = (hours[i] > 8) ? 1 : -1;
        //     currentSum += score;

        //     if(currentSum > 0) {
        //         maxLength = i + 1;
        //     }

        //     int targetSum = currentSum - 1;

        //     if(firstOccurrence.containsKey(targetSum)) {
        //         int j = firstOccurrence.get(targetSum);
        //         maxLength = Math.max(maxLength, i-j);
        //     }


        //     if(!firstOccurrence.containsKey(currentSum)) {
        //         firstOccurrence.put(currentSum, i);
        //     }
        // }
        // return maxLength;


        //Method 2: Using Monotonic Stack
        int n = hours.length;
        int[] P =new int[n+1];

        for(int i=0; i<n; i++) {
            int score = (hours[i] > 8) ? 1 : -1;
            P[i+1] = P[i] + score;
        }

        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        for(int i=0; i<n; i++) {
            if(P[i] < P[stack.peek()]) {
                stack.push(i);
            }
        }

        int maxLength =0;
        for(int i=n; i>=0; i--) {
            while(!stack.isEmpty() && P[i] > P[stack.peek()]) {
                int j = stack.pop();
                maxLength = Math.max(maxLength, i - j);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        LeetCode1124 solution = new LeetCode1124();
        int[] hours = {9,9,6,0,6,6,9};
        int result = solution.LongestWPI(hours);
        System.out.println(result);
    }
}
