package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_10_Advance_DSA_Maths_1_Modular_Arithmetic_GCD;
/*
Problem Description

You are given two positive numbers A and B . You need to find the maximum valued integer X such that:

X divides A i.e. A % X = 0
X and B are co-prime i.e. gcd(X, B) = 1


Problem Constraints

1 <= A, B <= 109



Input Format

First argument is an integer A.
Second argument is an integer B.



Output Format

Return an integer maximum value of X as descibed above.



Example Input

Input 1:

 A = 30
 B = 12
Input 2:

 A = 5
 B = 10


Example Output

Output 1:

 5
Output 2:

 1


Example Explanation

Explanation 1:

 All divisors of A are (1, 2, 3, 5, 6, 10, 15, 30).
 The maximum value is 5 such that A%5 == 0 and gcd(5,12) = 1
Explanation 2:

 1 is the only value such that A%5 == 0 and gcd(1,10) = 1
 */
public class LargestCoprimeDivisor {

    public static void main(String[] args) {
        LargestCoprimeDivisor coprimeDivisor = new LargestCoprimeDivisor();
        int a =30;
        int b =12;
        System.out.println(" find the maximum valued integer X="+coprimeDivisor.cpFact(a,b));
    }

    private int cpFact(int A, int B) {
        while (gcd(A, B) != 1){
            // dividing A by gcd(A, B)
            A = A / gcd(A, B);
        }
        return A;
    }
    private int gcd(int a, int b) {
        if(b == 0)
            return a;
        return gcd(b, a%b);
    }

    public int cpFactRecursive(int A, int B) {
        //Calculate HCF/GCD of A and B
        int X = gcd(A, B);
        //If HCF is 1, that means A and B are already co-prime
        //So, you can return A
        if (X == 1) {
            return A;
        }
        //If not repeat the process for the next factor of A
        //Ultimately the recurrsive call will give X == 1
        //and will return the largest value for largest co-prime divisor
        return cpFact(A / X, B);
    }
}
