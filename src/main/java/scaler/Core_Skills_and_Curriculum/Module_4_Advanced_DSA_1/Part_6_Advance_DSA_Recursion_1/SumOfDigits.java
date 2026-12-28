package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_6_Advance_DSA_Recursion_1;
/*
Problem Description
Given a number A, we need to find the sum of its digits using recursion.


Problem Constraints
1 <= A <= 109


Input Format
The first and only argument is an integer A.


Output Format
Return an integer denoting the sum of digits of the number A.


Example Input
Input 1:

 A = 46
Input 2:

 A = 11


Example Output
Output 1:

 10
Output 2:

 2


Example Explanation
Explanation 1:

 Sum of digits of 46 = 4 + 6 = 10
Explanation 2:

 Sum of digits of 11 = 1 + 1 = 2
 */
public class SumOfDigits {
    public static void main(String[] args) {
        SumOfDigits sumOfDigits = new SumOfDigits();
        int A = 10;
        System.out.println("Sum of Digits is="+sumOfDigits.sumOfDigits(A));
    }

    private int sumOfDigits(int A) {
        if(A/10 ==0)
            return A;

        return sumOfDigits(A/10) + A%10;
    }
}
