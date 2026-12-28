package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_5_Intermediate_DSA_Strings;
/*
Problem Description
You are given a character string A having length N, consisting of only lowercase and uppercase latin letters.

You have to toggle case of each character of string A. For e.g 'A' is changed to 'a', 'e' is changed to 'E', etc.



Problem Constraints
1 <= N <= 105

A[i] ∈ ['a'-'z', 'A'-'Z']



Input Format
First and only argument is a character string A.



Output Format
Return a character string.



Example Input
Input 1:

 A = "Hello"
Input 2:

 A = "tHiSiSaStRiNg"


Example Output
Output 1:

 hELLO
Output 2:

 ThIsIsAsTrInG


Example Explanation
Explanation 1:

 'H' changes to 'h'
 'e' changes to 'E'
 'l' changes to 'L'
 'l' changes to 'L'
 'o' changes to 'O'
Explanation 2:

 "tHiSiSaStRiNg" changes to "ThIsIsAsTrInG".
 */
public class ToggleCase {
    public static void main(String[] args) {
        ToggleCase toggleCase = new ToggleCase();
        String s= "Hello";

        System.out.println("Return Toggle String="+toggleCase.toggleString(s));
    }

    private String toggleString(String str) {
        StringBuilder builder = new StringBuilder();
        for(int i=0;i< str.length();i++){
            if(str.charAt(i) >='A' && str.charAt(i)<='Z')
                builder.append((char)(str.charAt(i)+32));
            else
                builder.append((char)(str.charAt(i) - 32));
        }
        return builder.toString();
    }
}
