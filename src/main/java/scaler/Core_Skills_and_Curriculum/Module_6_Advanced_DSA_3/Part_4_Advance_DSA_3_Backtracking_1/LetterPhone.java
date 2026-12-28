package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_4_Advance_DSA_3_Backtracking_1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/*
Q1. Letter Phone
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a digit string A, return all possible letter combinations that the number could represent.

A mapping of digit to letters (just like on the telephone buttons) is given below.



The digit 0 maps to 0 itself. The digit 1 maps to 1 itself.

NOTE: Make sure the returned strings are lexicographically sorted.



Problem Constraints

1 <= |A| <= 10



Input Format

The only argument is a digit string A.



Output Format

Return a string array denoting the possible letter combinations.



Example Input

Input 1:

 A = "23"
Input 2:

 A = "012"


Example Output

Output 1:

 ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"]
Output 2:

 ["01a", "01b", "01c"]


Example Explanation

Explanation 1:

 There are 9 possible letter combinations.
Explanation 2:

 Only 3 possible letter combinations.
 */
public class LetterPhone {
    public static void main(String[] args) {
        LetterPhone letterPhone = new LetterPhone();
        String input = "23";
        System.out.println("Return a string array denoting the possible letter combinations.");
        System.out.println(letterPhone.letterCombinations(input));
    }
    Map<Integer,String> letterContains = new HashMap<>();
    private ArrayList<String> letterCombinations(String input) {
        letterContains.put(0,"0");  letterContains.put(1,"1");
        letterContains.put(2,"abc");letterContains.put(3,"def");letterContains.put(4,"ghi");letterContains.put(5,"jkl"); letterContains.put(6,"mno");
        letterContains.put(7,"pqrs");letterContains.put(8,"tuv");letterContains.put(9,"wxyz");

        ArrayList<String> ans = new ArrayList<>();
        String current = "";
        generateLetterCombinatatins(input,0,current,ans);

        return ans;
    }

    private void generateLetterCombinatatins(String input, int idx, String current, ArrayList<String> ans) {
        if(idx == input.length()){
            ans.add(current);
            return;
        }
        int digit = input.charAt(current.length()) - '0';
        int n = letterContains.get(digit).length();
        for(int i=0;i<n;i++){
            generateLetterCombinatatins(input,idx+1,current+letterContains.get(digit).charAt(i),ans);
        }
    }
}
