package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_5_Intermediate_DSA_Strings;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Given the array of strings A, you need to find the longest string S, which is the prefix of ALL the strings in the array.

The longest common prefix for a pair of strings S1 and S2 is the longest string S which is the prefix of both S1 and S2.

Example: the longest common prefix of "abcdefgh" and "abcefgh" is "abc".



Problem Constraints
0 <= sum of length of all strings <= 1000000



Input Format
The only argument given is an array of strings A.



Output Format
Return the longest common prefix of all strings in A.



Example Input
Input 1:

A = ["abcdefgh", "aefghijk", "abcefgh"]
Input 2:

A = ["abab", "ab", "abcd"];


Example Output
Output 1:

"a"
Output 2:

"ab"


Example Explanation
Explanation 1:

Longest common prefix of all the strings is "a".
Explanation 2:

Longest common prefix of all the strings is "ab".

 */
public class LongestCommonPrefix {
    public static void main(String[] args) {
        LongestCommonPrefix prefix = new LongestCommonPrefix();
        // output a
        ArrayList<String> arr = new ArrayList<>(Arrays.asList("abcdefgh", "aefghijk", "abcefgh"));
        //output ab
        //ArrayList<String> arr = new ArrayList<>(Arrays.asList("abab", "ab", "abcd"));
        System.out.println("Longest common prefix of all the strings is =" + longestCommonPrefix(arr));
    }

    private static String longestCommonPrefix(ArrayList<String> arr) {
        if (arr == null || arr.isEmpty()) {
            return "";
        }
        String prefix = arr.get(0);
        for (int i = 1; i < arr.size(); i++) {
            int j = 0;
            while (j < prefix.length() && j < arr.get(i).length() && prefix.charAt(j) == arr.get(i).charAt(j)) {
                j++;
            }
            prefix = prefix.substring(0, j);
            if (prefix.isEmpty()) {
                break;
            }
        }
        return prefix;
    }
}
