package Strings;

public class AddTwoBinaryStrings {
    // Question: Given two binary strings s1 and s2, the task is to return their sum.The input strings may contain leading zeros but the output string should not have any leading zeros.

    public static String trimLeadingZeroes(String s) {
        int firstOne = s.indexOf('1');
        return firstOne == -1 ? "0" : s.substring(firstOne);
    }

    public static String binarySum(String s1, String s2) {
        s1 = trimLeadingZeroes(s1);
        s2 = trimLeadingZeroes(s2);

        int m = s1.length();
        int n = s2.length();

        if(m<n) {
            return binarySum(s2, s1);
        }

        StringBuilder res = new StringBuilder();
        int j = n-1;
        int carry = 0;

        for(int i=m-1; i>=0; i--) {
            int bit1 = s1.charAt(i) - '0';
            int sum = bit1 + carry;

            if (j>=0) {
                int bit2 = s2.charAt(j);
                sum += bit2;
                j--;
            }

            int bit = sum%2;
            carry = sum/2;

            res.append((char)(bit + '0'));
        }

        if (carry > 0) {
            res.append('1');
        }

        return res.reverse().toString();
    }

    public static void main(String[] args) {
        String s1 = "1101";
        String s2 = "111";

        System.out.println(binarySum(s1, s2));
    }
}
