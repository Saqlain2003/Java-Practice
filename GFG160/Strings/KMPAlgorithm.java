package Strings;

import java.util.ArrayList;

public class KMPAlgorithm {
    //Question: Given two strings txt and pat, the task is to return all indices of occurrences of pat within txt.

    // Method 1: Naive Approach - O(n*m) Time and O(1) Space
    // The naive approach is to use two nested loops, the outer loop for picking an element from the text and the inner loop for finding another occurrence of the picked character in the pattern. If characters match, we continue to check the next characters in the pattern and text. If all characters of the pattern are found in the text, we return the starting index of the pattern in the text. If no such index is found, we return -1.

    // Method 2: [Expected Approach] KMP Algorithm - O(n + m) Time and O(m) Space
    // The KMP algorithm is an efficient string matching algorithm that avoids unnecessary comparisons by using information from previous matches. It preprocesses the pattern to create a longest prefix-suffix (LPS) array, which is then used to skip characters in the text when a mismatch occurs.

    public static void LPSArray(String pat, int[] lps) {
        int m = pat.length();
        lps[0] = 0;
        int len = 0;

        int i = 1;
        while (i < m) {
            if (pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            }
            else {
                if (len != 0) {
                    len = lps[len - 1];
                }
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }
    public static ArrayList<Integer> KMPSearch(String txt, String pat) {
        int n = txt.length();
        int m = pat.length();

        int[] lps = new int[m];
        LPSArray(pat, lps);

        ArrayList<Integer> res = new ArrayList<>();

        int i = 0;
        int j = 0;
            while (i < n) {
                if (txt.charAt(i) == pat.charAt(j)) {
                    i++;
                    j++;

                    if (j == m) {
                        res.add(i-j);
                        j = lps[j-1];
                    }
                }
                else {
                    if (j != 0) {
                        j = lps[j-1];
                    }
                    else {
                        i++;
                    }
                }
            }
        return res;
    }
    public static void main(String[] args) {
        String txt = "ababcabcabababd";
        String pat = "ababd";
        ArrayList<Integer> result = KMPSearch(txt, pat);
        for (int i : result) {
            System.out.print(i);
        }
    }
}
