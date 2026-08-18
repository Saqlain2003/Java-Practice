package Strings;

public class StringToInteger {
    // Question: Given a string s, convert it into integer format without utilizing any built-in functions. Refer the below steps to know about atoi() function.

    // Skip any leading whitespaces.
    // Check for a sign ('+' or '-'), default to positive if no sign is present.
    // Read the integer by ignoring leading zeros until a non-digit character is encountered or end of the string is reached. If no digits are present, return 0.
    // If the integer is greater than 231 – 1, then return 231 – 1 and if the integer is smaller than -231, then return -231.

    public static int atoi(String s) {
        int res = 0;
        int sign = 1;
        int idx = 0;
        while (idx<s.length() && s.charAt(idx) == ' ') {
            idx++;
        }

        if(idx<s.length() && s.charAt(idx) == '-' || s.charAt(idx) == '+') {
            if(s.charAt(idx++) == '-') {
                sign = -1;
            }
        }

        while (idx < s.length() && s.charAt(idx) >= '0' && s.charAt(idx) <= '9') {
            if(res > Integer.MAX_VALUE/10 || res == Integer.MAX_VALUE/10 && s.charAt(idx) -'0' > 7) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            res = res*10 + (s.charAt(idx++) - '0');
        }
        return res*sign;
    }

    public static void main(String[] args) {
        String s = "   -42gh6";
        System.out.println(atoi(s));
    }
}