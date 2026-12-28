package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_11_Advance_DSA_Maths_2_Combinatorics_Basics;
/*
Q1. Consecutive Numbers Sum
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given a positive integer A.

Return the number of ways it can be written as a sum of consecutive positive integers.



Problem Constraints
1 <= A <= 109



Input Format
The first and the only argument of input contains an integer, A.



Output Format
Return an integer, representing the answer as described in the problem statement.



Example Input
Input 1:

 A = 5
Input 2:

 A = 15


Example Output
Output 1:

 2
Output 2:

 4


Example Explanation
Explanation 1:

 The 2 ways are:
 => [5]
 => [2, 3]
Explanation 2:

 The 4 ways are:
 => [15]
 => [7, 8]
 => [4, 5, 6]
 => [1, 2, 3, 4, 5]
 */
public class ConsecutiveNumbersSum {
    public static void main(String[] args) {
        ConsecutiveNumbersSum sum = new ConsecutiveNumbersSum();
        int n=15;
        System.out.println("find ConsecutiveNumbersSum ="+sum.ConsecutiveNumbersSum(n));
    }

    private int ConsecutiveNumbersSum(int A) {
        int count = 0;
        int i=1;
        while(A>0){
        A = A-i;
        if(A % i ==0)
            count++;
        i++;
        }
        return count;
    }
}
