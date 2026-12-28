package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_1_Advance_DSA_3_Maths_Combinatorics_Basics;
/*
Q2. Excel Column Title
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a positive integer A, return its corresponding column title as it appears in an Excel sheet.







For example:

    1 -> A
    2 -> B
    3 -> C
    ...
    26 -> Z
    27 -> AA
    28 -> AB









Problem Constraints

1 <= A <= 109



Input Format

First and only argument of input contains single integer A



Output Format

Return a string denoting the corresponding title.



Example Input

Input 1:

A = 3
Input 2:


A = 27


Example Output

Output 1:

"C"
Output 2:

"AA"


Example Explanation

Explanation 1:


3 corrseponds to C.
Explanation 2:

    1 -> A,
    2 -> B,
    3 -> C,
    ...
    26 -> Z,
    27 -> AA,
    28 -> AB

 */
public class ExcelColumnTitle {

    public static void main(String[] args) {
        ExcelColumnTitle columnTitle = new ExcelColumnTitle();
        int input = 29;
        System.out.println("String denoting the corresponding title="+columnTitle.convertToTitle(input));
    }

    private String convertToTitle(int input) {
        StringBuilder buff = new StringBuilder();
        while(input!=0){
            int reminder = input%26;
            input = input /26;
            if(reminder == 0) {
                reminder = 26;
                input --;
            }
            buff = buff.append((char) ('A' + reminder - 1));

        }

        return buff.reverse().toString();
    }
}
