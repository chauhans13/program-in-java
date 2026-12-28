package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_6_Advance_DSA_Recursion_1;

/*
Problem Description
Write a recursive function that checks whether string A is a palindrome or Not.
Return 1 if the string A is a palindrome, else return 0.

Note: A palindrome is a string that's the same when read forward and backward.



Problem Constraints
1 <= |A| <= 50000

String A consists only of lowercase letters.



Input Format
The first and only argument is a string A.



Output Format
Return 1 if the string A is a palindrome, else return 0.



Example Input
Input 1:

 A = "naman"
Input 2:

 A = "strings"


Example Output
Output 1:

 1
Output 2:

 0


Example Explanation
Explanation 1:

 "naman" is a palindomic string, so return 1.
Explanation 2:

 "strings" is not a palindrome, so return 0.
 */
public class CheckPalindrome {
    public static void main(String[] args) {
        CheckPalindrome palindrome = new CheckPalindrome();
        String A ="naman";
        System.out.println("whether string A is a palindrome or Not.\n" +
                "Return 1 if the string A is a palindrome, else return 0.="+palindrome.checkPalindrome(A));
    }

    private int checkPalindrome(String A) {
        int s = 0;
        int e = A.length() - 1;
        return isPalindrome(A , s + 1, e - 1);
    }
    public int isPalindrome(String A , int s , int e){
        if(s == e || s > e){
            return 1;
        }
        if(A.charAt(s) != A.charAt(e)){
            return 0;
        }
        int ans = isPalindrome(A , s + 1 , e -1);
        return ans;
    }
}
