package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_4_Advance_DSA_3_Backtracking_1;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Generate all Parentheses II
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an integer A pairs of parentheses, write a function to generate all combinations of well-formed parentheses of length 2*A.



Problem Constraints

1 <= A <= 10



Input Format

First and only argument is integer A.



Output Format

Return a sorted list of all possible parenthesis.



Example Input

Input 1:

A = 3
Input 2:

A = 1


Example Output

Output 1:

[ "((()))", "(()())", "(())()", "()(())", "()()()" ]
Output 2:

[ "()" ]


Example Explanation

Explanation 1:

 All paranthesis are given in the output list.
Explanation 2:

 All paranthesis are given in the output list.
 */
public class GenerateAllParentheses {
    public static void main(String[] args) {
        GenerateAllParentheses allParentheses = new GenerateAllParentheses();
        int input = 1;
        System.out.println("Return a sorted list of all possible parenthesis.=");

        System.out.println(allParentheses.generateParenthesis(input));
    }
    ArrayList<String> ans = new ArrayList<>();
    private ArrayList<String> generateParenthesis(int input) {

        generate(0, input, 0, 0, "");
        return ans;
    }

    public void generate (int indx, int input, int open, int close, String str) {
        if (indx == 2*input) {
            ans.add(str);
            return;
        }

        if (open < input) {
            generate (indx+1, input, open+1, close, str+'(');
        }

        if (close < open) {
            generate (indx+1, input, open, close+1, str+')');
        }
    }

}
