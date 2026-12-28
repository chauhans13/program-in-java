package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_8_Advance_DSA_Backtracking;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Generate all Parentheses II
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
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
public class GenerateAllParenthesesII {
    public static void main(String[] args) {
        GenerateAllParenthesesII allParenthesesII = new GenerateAllParenthesesII();
        int n =3;
        System.out.println("Return a sorted list of all possible parenthesis.="+ allParenthesesII.generateParenthesis(n));
    }
    ArrayList<String> list=new ArrayList<>();
    private ArrayList<String> generateParenthesis(int A) {
        int open=A;
        int closed=A;
        String s="";
        generateParenthesis(open,closed,s);
        return list;
    }
    public void generateParenthesis(int open,int closed,String s){
        if(open==0 && closed==0){
            list.add(s);
            return;
        }
        if(open>0){
            generateParenthesis(open-1,closed,s+"(");
        }
        if(open<closed){
            generateParenthesis(open,closed-1,s+")");
        }
    }
}
