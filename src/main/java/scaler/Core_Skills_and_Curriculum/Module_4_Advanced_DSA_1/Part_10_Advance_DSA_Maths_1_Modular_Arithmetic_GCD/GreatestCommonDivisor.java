package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_10_Advance_DSA_Maths_1_Modular_Arithmetic_GCD;

/*
Problem Description
Given 2 non-negative integers A and B, find gcd(A, B)

GCD of 2 integers A and B is defined as the greatest integer 'g' such that 'g' is a divisor of both A and B. Both A and B fit in a 32 bit signed integer.

Note: DO NOT USE LIBRARY FUNCTIONS.



Problem Constraints
0 <= A, B <= 109



Input Format
First argument is an integer A.
Second argument is an integer B.



Output Format
Return an integer denoting the gcd(A, B).



Example Input
Input 1:

A = 4
B = 6
Input 2:

A = 6
B = 7


Example Output
Output 1:

 2
Output 2:

 1


Example Explanation
Explanation 1:

 2 divides both 4 and 6
Explanation 2:

 1 divides both 6 and 7
 */
public class GreatestCommonDivisor {
    public static void main(String[] args) {
        GreatestCommonDivisor gcd = new GreatestCommonDivisor();
        int a = 4;
        int b = 6;
        System.out.println("GCD is="+gcd.gcd(a,b));
    }

    private int gcd(int a, int b) {
        if(b == 0)
            return a;
        return gcd(b, a%b);
    }
}
