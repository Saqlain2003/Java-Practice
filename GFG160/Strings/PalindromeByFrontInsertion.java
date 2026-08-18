package Strings;

public class PalindromeByFrontInsertion {
    //Question: Given a string s consisting of only lowercase English letters, find the minimum number of characters that need to be added to the front of s to make it a palindrome.

    //Method 1: Naive Approach - O(n^2) Time and O(1) Space
    // The naive approach is to check if the string is a palindrome. If it is not, we remove the last character and check again until we find a palindrome. The number of characters removed will be the number of characters that need to be added to the front of the original string to make it a palindrome.

    //Method 2: [Expected Approach] KMP Algorithm - O(n) Time and O(n) Space
    // The KMP algorithm can be used to find the longest palindromic prefix of the string. We can create a new string by concatenating the original string, a special character (to avoid overlap), and the reverse of the original string. Then, we can use the KMP algorithm to find the longest prefix which is also a suffix in this new string. The number of characters to be added will be the length of the original string minus the length of this longest prefix.

    private static int computeLPS(String str) {
        int n = str.length();
        int[] lps = new int[n];

        int len = 0;
        lps[0] = 0;
        int i = 1;
        while(i < n) {
            if(str.charAt(i) == str.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if(len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps[n - 1];
    }
    public static int minCharsByKMP(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String concat = s + "$" + rev;

        int lps = computeLPS(concat);
        return s.length() - lps;
    }

    //Method 3: [Expected Approach] Manacher's Algorithm - O(n) Time and O(n) Space
    // The Manacher's algorithm is an efficient algorithm to find the longest palindromic substring in linear time. We can use this algorithm to find the longest palindromic prefix of the string. The number of characters to be added will be the length of the original string minus the length of this longest palindromic prefix.
    public static int minCharsByManacher(String s) {
        if (s == null || s.length() == 0) return 0;
        
        // 1. Inject the '#' symbols
        StringBuilder builder = new StringBuilder();
        builder.append('#');
        for (char c : s.toCharArray()) {
            builder.append(c).append('#');
        }
        String modString = builder.toString();
        
        int[] pArray = new int[modString.length()]; 
        int center = 0; 
        int rightEdge = 0; 
        int longestStartingAtZero = 0;
        
        for (int i = 0; i < modString.length(); i++) {
            
            // Find the mirror of our current position 'i'
            int mirror = (2 * center) - i;
            
            // If we are inside the known right edge, copy the mirror's score!
            // (We take the minimum to prevent bleeding past the right edge)
            if (i < rightEdge) {
                pArray[i] = Math.min(rightEdge - i, pArray[mirror]);
            }
            
            // Expand outward manually just in case the palindrome is even bigger
            int left = i - (1 + pArray[i]);
            int right = i + (1 + pArray[i]);
            
            while (left >= 0 && right < modString.length() && 
                   modString.charAt(left) == modString.charAt(right)) {
                pArray[i]++;
                left--;
                right++;
            }
            
            // If this new palindrome stretches further right than our old one, update our boundaries
            if (i + pArray[i] > rightEdge) {
                center = i;
                rightEdge = i + pArray[i];
            }
            
            // SPECIFIC TO THIS PROBLEM: 
            // If a palindrome's left edge touches the very beginning (index 0)
            // we want to track its length.
            if (i - pArray[i] == 0) {
                longestStartingAtZero = Math.max(longestStartingAtZero, pArray[i]);
            }
        }
        
        // The answer is the original string length minus the longest palindrome at the start
        return s.length() - longestStartingAtZero;
    }

    public static void main(String[] args) {
        String str = "aacecaaaa";
        int res = minCharsByKMP(str);
        System.out.println(res);
        System.out.println(str);
        int resManacher = minCharsByManacher(str);
        System.out.println(resManacher);
    }
}
