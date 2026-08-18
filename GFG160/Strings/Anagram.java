package Strings;

import java.util.Arrays;
import java.util.HashMap;

public class Anagram {
    // Question: Given two non-empty strings s1 and s2 of lowercase letters, determine if they are anagrams — i.e., if they contain the same characters with the same frequencies.

    // Method 1: Noon Method - Time Complexity O(n*log(n) + m*log(m)) Space Complexity O(n + m) - Sort both strings and compare them. If they are equal, then they are anagrams. 

    public static boolean isAnagramBySorting(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return false;
        }

        char[] s1Array = s1.toCharArray();
        char[] s2Array = s2.toCharArray();

        Arrays.sort(s1Array);
        Arrays.sort(s2Array);

        return Arrays.equals(s1Array, s2Array);
    }

    // Method 2: [Expected Approach 1] Using Hash Map or Dictionary - O(n + m) Time and O(1) Space
    // The idea is to use a hash map or dictionary count the frequency of each character in both the input strings. If the frequency of every character matches in both strings, then the strings are anagrams. 
    
    public static boolean isAnagramByHashMap(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return false;
        }

        HashMap<Character, Integer> charCount = new HashMap<>();

        for (char ch : s1.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
        }
        for (char ch : s2.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) - 1);
        }
        for (var pair : charCount.entrySet()) {
            if(pair.getValue() != 0) {
                return false;
            }
        }
        return true;
    }

    // Method 3: [Expected Approach 2] Using Frequency Array - O(n + m) Time and O(1) Space
    // Instead of using a hash map to store the frequency of each character, we can create a frequency array of size 26 by using characters as index in this array. The frequency of ‘a’ is going to be stored at index 0, ‘b’ at 1, and so on. To find the index of a character, we subtract character a’s ASCII value from the ASCII value of the character.

    public static boolean isAnagramByArray(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }
        for(int i=0; i<s2.length(); i++) {
            freq[s2.charAt(i) - 'a']--;
        }
        for(int i: freq){
            if(i!=0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        System.out.println(isAnagramBySorting(s1, s2));
        System.out.println(isAnagramByHashMap(s1, s2)); 
        System.out.println(isAnagramByArray(s1, s2));
    }
}
