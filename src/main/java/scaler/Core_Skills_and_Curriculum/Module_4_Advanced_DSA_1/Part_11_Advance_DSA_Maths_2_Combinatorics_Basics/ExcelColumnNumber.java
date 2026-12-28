package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_11_Advance_DSA_Maths_2_Combinatorics_Basics;

/*
Q2. Excel Column Number
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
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
        String A ="AB";
        System.out.println(""+columnNumber.titleToNumber(A));
    }

    private int titleToNumber(String A) {

        int len = A.length();
        int columnNumber = 0;
        int j = 0;
        for( int i=len-1; i>=0; i-- ) {
            int value = A.charAt(i) - 'A' + 1;
            columnNumber = columnNumber + ( (int) ( Math.pow( 26, j) ) * value );
            j += 1;
        }
        return columnNumber;

    }
}
