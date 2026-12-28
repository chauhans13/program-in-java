package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_1_Advance_DSA_3_Maths_Combinatorics_Basics;
/*
Q1. Excel Column Number
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a column title as appears in an Excel sheet, return its corresponding column number.



Problem Constraints

1 <= length of the column title <= 5



Input Format

The only argument is a string that represents the column title in the excel sheet.



Output Format

Return a single integer that represents the corresponding column number.



Example Input

Input 1:

 AB
Input 2:

 BB


Example Output

Output 1:

 28
Output 2:

 54


Example Explanation

Explanation 1:

 A -> 1
 B -> 2
 C -> 3
 ...
 Z -> 26
 AA -> 27
 AB -> 28
Explanation 2:

 A -> 1
 B -> 2
 C -> 3
 ...
 Z -> 26
 AA -> 27
 AB -> 28
 ...
 AZ -> 52
 BA -> 53
 BB -> 54
 */
public class ExcelColumnNumber {
    public static void main(String[] args) {
        ExcelColumnNumber columnNumber = new ExcelColumnNumber();
        String input = "AB";
        System.out.println("Return a single integer that represents the corresponding column number="+columnNumber.titleToNumber(input));
    }

    private int titleToNumber(String input) {
        int num=0;
        for(int i=0;i<input.length();i++){
            int res=input.charAt(i)-64;
            num=num*26+res;
        }
        return num;
    }
}
