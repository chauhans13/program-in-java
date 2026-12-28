package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_5_Intermediate_DSA_Strings;
/*
Problem Description
Given a string A, you are asked to reverse the string and return the reversed string.



Problem Constraints
1 <= |A| <= 105

String A consist only of lowercase characters.



Input Format
First and only argument is a string A.



Output Format
Return a string denoting the reversed string.



Example Input
Input 1:

 A = "scaler"
Input 2:

 A = "academy"


Example Output
Output 1:

 "relacs"
Output 2:

 "ymedaca"


Example Explanation
Explanation 1:

 Reverse the given string.
 */
public class SimpleReverse {
    public static void main(String[] args) {
        SimpleReverse simpleReverse = new SimpleReverse();
        String str = "academy";

        System.out.println("Reverse the given string="+simpleReverse.simpleReverseString(str));
    }

    private String simpleReverseString(String str) {
        StringBuilder rev = new StringBuilder();
        for(int i=str.length()-1;i>=0;i--){
            rev.append(str.charAt(i));
        }
        return rev.toString();
    }
}
