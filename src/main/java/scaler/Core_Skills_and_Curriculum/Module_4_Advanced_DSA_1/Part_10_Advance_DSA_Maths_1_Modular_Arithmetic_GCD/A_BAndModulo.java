package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_10_Advance_DSA_Maths_1_Modular_Arithmetic_GCD;
/*
Problem Description
Given two integers A and B, find the greatest possible positive integer M, such that A % M = B % M.



Problem Constraints
1 <= A, B <= 109
A != B



Input Format
The first argument is an integer A.
The second argument is an integer B.



Output Format
Return an integer denoting the greatest possible positive M.



Example Input
Input 1:

A = 1
B = 2
Input 2:

A = 5
B = 10


Example Output
Output 1:

1
Output 2:

5


Example Explanation
Explanation 1:

1 is the largest value of M such that A % M == B % M.
Explanation 2:

For M = 5, A % M = 0 and B % M = 0.

No value greater than M = 5, satisfies the condition.
 */
public class A_BAndModulo {
    public static void main(String[] args) {
        A_BAndModulo grt = new A_BAndModulo();
       // output 1341076
        int A = 6816621;
        int B = 8157697;

        System.out.println("Given two integers A and B, find the greatest possible positive integer M, such that A % M = B % M="+grt.findMaxGCD(A,B));
    }

    private int findMaxGCD(int A, int B) {
        int val;
        if(A > B) {
            val = A-B;
        }
        else {
            val = B-A;
        }

        if(A % val == B % val) {
            return val;
        }

        return 0;

    }
 /*
   // Greatest positive integer M such that A % M = B % M

        A % M = B % M
        (A % M) - (B % M) = 0
        Adding M both sides
        (A % M) - (B % M) + M = 0 + M
        Taking % M both the sides
        ( (A % M) - (B % M) + M ) % M = (0 + M) % M
        ( A - B) % M = M % M
        ( A - B) % M = 0
        M should be greatest...so M can Maximum be A - B

      //  if( A > B ) {
    //    return (A-B) ;
   // }
    // otherwise B > A
      //  return (B-A);

  */
}
