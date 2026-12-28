package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_3_Advance_DSA_4_LabSessionOnInterviewProblems_1;

import scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_1_Advance_DSA_3_Heaps_Introduction.MinimumLargestElement;

import java.text.BreakIterator;
import java.util.Arrays;

/*
Q4. Minimum Window Substring
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given two strings A and B of lengths m and n respectively, return the minimum window substring of A such that every character in B (including duplicates) is included in the window. If there is no such substring, return "-1".

When there are multiple answers, return the one which appears first in A.


Problem Constraints

m == A.length
n == B.length
1 <= m, n <= 105
A and B consist of uppercase and lowercase English letters.


Input Format

First argument is a string A and second argument is a string B.


Output Format

Return a string.


Example Input

Input 1:
A = "ADOBECODEBANC"
B = "ABC"
Input 2:
A = "abaca"
B = "aa"
Input 3:
A = "a"
B = "aa"


Example Output

Output 1:
"BANC"
Output 2:
 "aba"
Output 3:
 "-1"


Example Explanation

Explanation 1:
 The minimum window substring "BANC" includes 'A', 'B', and 'C' from string B.
Explanation 2:
Both "aba" and "aca" are the shortest substrings of A that contain all characters of B.
However, since "aba" appears before "aca" in A, we return "aba".
Explanation 3:
Both 'a's from B must be included in the window.
Since the largest window of A only has one 'a', return "-1".
 */
public class MinimumWindowSubstring {
    public static void main(String[] args) {

        MinimumWindowSubstring minimumWindowSubstring = new MinimumWindowSubstring();
        String str = "ADOBECODEBANC";
        String str1 = "ABC";
        System.out.println("Return the minimum window substring of A such that every character in B (including duplicates)");
        System.out.println(minimumWindowSubstring.minWindow(str,str1));

    }

    private String minWindow(String str, String str1) {
        int[] freqB = new int[52];
        for(int i=0;i<str1.length();i++){
            int idx = getIndex(str1.charAt(i));
            freqB[idx]++;
        }
        int[] freqA = new int[52];
        int ans = Integer.MAX_VALUE;
        int l = 0;
        int r =0;
        int finalL = -1;
        int finalR = -1;
        while(r<str.length()){
            char ch = str.charAt(r);
            freqA[getIndex(ch)]++;
            while(isMatch(freqA,freqB)){
                if(r-l+1<ans){
                    ans = r-l+1;
                    finalL = l;
                    finalR = r;
                }
                freqA[getIndex(str.charAt(l))]--;
                l++;
            }
            r++;
        }
        return ans == Integer.MAX_VALUE?"-1":str.substring(finalL,finalR+1);
    }

    private boolean isMatch(int[] arr1, int[] arr2) {

        for(int i=0;i<arr1.length;i++){
            if(arr1[i]<arr2[i]){
                return false;
            }
        }
        return true;
    }

    private int getIndex(char ch) {
        if(ch>='a' && ch<='z')
            return ch - 'a';
        else
            return ch - 'A' + 26;
    }
}
