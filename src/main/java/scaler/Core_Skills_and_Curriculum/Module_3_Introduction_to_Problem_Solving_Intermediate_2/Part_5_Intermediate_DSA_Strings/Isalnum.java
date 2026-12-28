package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_5_Intermediate_DSA_Strings;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
You are given a function isalpha() consisting of a character array A.

Return 1 if all the characters of a character array are alphanumeric (a-z, A-Z, and 0-9) else, return 0.



Problem Constraints
1 <= |A| <= 105



Input Format
Only argument is a character array A.



Output Format
Return 1 if all the characters of the character array are alphanumeric (a-z, A-Z and 0-9), else return 0.



Example Input
Input 1:

 A = ['S', 'c', 'a', 'l', 'e', 'r', 'A', 'c', 'a', 'd', 'e', 'm', 'y', '2', '0', '2', '0']
Input 2:

 A = ['S', 'c', 'a', 'l', 'e', 'r', '#', '2', '0', '2', '0']


Example Output
Output 1:

 1
Output 2:

 0


Example Explanation
Explanation 1:

 All the characters are alphanumeric.
Explanation 2:

 All the characters are NOT alphabets i.e ('#').
 */
public class Isalnum {
    public static void main(String[] args) {
     Isalnum isalnum = new Isalnum();
       // ArrayList<Character> arr = new ArrayList<>(Arrays.asList('S'));
        ArrayList<Character> arr = new ArrayList<>(Arrays.asList('S', 'c', 'a', 'l', 'e', 'r', 'A', 'c', 'a', 'd', 'e', 'm', 'y', '2', '0', '2', '0'));
        System.out.println("Return 1 if all the characters of the character array are alphanumeric (a-z, A-Z and 0-9), else return 0="+
                isalnum.isAlphaNum(arr));
    }

    private int isAlphaNum(ArrayList<Character> arr) {
        for (char c : arr) {
            if (!Character.isLetterOrDigit(c)) {
                return 0;
            }
        }
        return 1;
        /*for(int i=0;i<arr.size();i++){
            boolean isAlphaNum = (arr.get(i)<='A' && arr.get(i)<='Z') ||  (arr.get(i)<='a' && arr.get(i)<='z')  ||  (arr.get(i)<='1' && arr.get(i)<='9');
            if(!isAlphaNum)
                return 0;
        }
        return 1;*/
    }
}
