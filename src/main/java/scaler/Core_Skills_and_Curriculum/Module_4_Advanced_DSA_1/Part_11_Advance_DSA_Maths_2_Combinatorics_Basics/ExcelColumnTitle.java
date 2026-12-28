package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_11_Advance_DSA_Maths_2_Combinatorics_Basics;

/*
 Excel Column Title
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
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
        int n = 3;
        System.out.println("Return a string denoting the corresponding title.="+columnTitle.convertToTitle(n));
    }

    private String convertToTitle(int A) {
        String ans ="";
        while(A > 0) {
            ans=  (char) (((A-1)% 26) + 'A') + ans ;
            A = (A-1)/26;
        }

        return ans;
    }
}
