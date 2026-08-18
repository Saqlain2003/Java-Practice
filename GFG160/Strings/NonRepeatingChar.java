package Strings;
 
import java.util.Arrays;

public class NonRepeatingChar{
    // Question: Given a string s of lowercase English letters, the task is to find the first non-repeating character. If there is no such character, return '$'.

    //Method 1: Brute Force- Using Nested Loop – O(n^2) Time and O(1) Space
    // The idea is to use two nested loops, the outer loop for picking an element and the inner loop for finding another occurrence of the picked character in the string. As soon as we find a character which has only one occurrence in the input string, return it. If all characters have multiple occurrences, return '$'.

    //Method 2: [Efficient Approach 1] Using Frequency Array (Two Traversal) – O(2*n) Time and O(MAX_CHAR ) Space
    // The efficient approach is to either use an array of size MAX_CHAR  to store the frequencies of each character. Traverse the input string twice:

    // First traversal is to count the frequency of each character.  
    // Second traversal to find the first character in string with a frequency of one.
    private static final int MAX_CHAR = 26;

    public static char nonRepeatingTwoTraversal(String s) {
        int[] freq = new int[MAX_CHAR];

        for(char ch : s.toCharArray()) {
            freq[ch -'a']++;
        }

        for(char ch : s.toCharArray()) {
            if(freq[ch - 'a'] == 1) {
                return ch;
            }
        }
        return '$';
    }

    //Method 3: By Storing Indices (Single Traversal) – O(n) Time and O(MAX_CHAR ) Space
    // The above approach can be optimized using a single traversal of the string. The idea is to maintain a visited array of size MAX_CHAR initialized to -1, indicating no characters have been seen yet. Now, we iterate through the string:

    // If a character is seen for the first time, its index is stored in the array. 
    // If the character is found again then its array value is set to -2 to represent this character is now repeating. 
    // After the string traversal, traverse the visited array and check if value in the array is not equal to -1 or -2 (means, this character is not repeating). We then find the smallest positive index from these values to find the first non-repeating character. If no such index is found, return '$'.

    public static char nonRepeatingOneTraversal(String s) {
        int[] vis = new int[MAX_CHAR];
        Arrays.fill(vis, -1);

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(vis[ch - 'a'] == -1) {
                vis[ch -'a'] = i;
            }        
            else { 
                vis[ch - 'a'] = -2;
            }
        }

        int idx = Integer.MAX_VALUE;
        for(int i=0; i<MAX_CHAR; i++) {
            if(vis[i]>=0) {
                idx = Math.min(idx, vis[i]);
            }
        }
        return (idx == Integer.MAX_VALUE) ? '$' : s.charAt(idx);
    }

    public static void main(String[] args) {
        String s = "nazreen";

        System.out.println(nonRepeatingOneTraversal(s));
    }
}