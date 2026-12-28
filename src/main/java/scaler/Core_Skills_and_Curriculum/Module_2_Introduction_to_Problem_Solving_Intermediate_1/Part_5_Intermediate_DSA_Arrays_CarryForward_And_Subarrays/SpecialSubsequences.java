package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_5_Intermediate_DSA_Arrays_CarryForward_And_Subarrays;
/*
Problem Description
You have given a string A having Uppercase English letters.

You have to find how many times subsequence "AG" is there in the given string.

NOTE: Return the answer modulo 109 + 7 as the answer can be very large.



Problem Constraints
1 <= length(A) <= 105



Input Format
First and only argument is a string A.



Output Format
Return an integer denoting the answer.



Example Input
Input 1:

 A = "ABCGAG"
Input 2:

 A = "GAB"


Example Output
Output 1:

 3
Output 2:

 0


Example Explanation
Explanation 1:

 Subsequence "AG" is 3 times in given string
Explanation 2:

 There is no subsequence "AG" in the given string.
 */
public class SpecialSubsequences {

    public static void main(String[] args) {
        SpecialSubsequences subsequences = new SpecialSubsequences();
        String str = "ABCGAG";
        String findStr = "AG";

        System.out.println("count SpecialSubsequences ="+subsequences.countOfSubSequences(str,findStr));
    }
    public long countOfSubSequences(String str, String findStr){
        long count = 0;
        long prefixSum = 0;

        for(int i =0;i<str.length();i++){
         if(findStr.charAt(0) == str.charAt(i)) prefixSum ++;
         if(findStr.charAt(1)== str.charAt(i)) count +=prefixSum;
        }
        return count;
    }

    public int countOfSubSequences(String str){
        long count = 0;
        long prefixSum = 0;

        for(int i =0;i<str.length();i++){
            if("AG".charAt(0) == str.charAt(i)) prefixSum ++;
            if("AG".charAt(1)== str.charAt(i)) count +=prefixSum;
        }
        return (int) (count%1000000007);
    }
}
