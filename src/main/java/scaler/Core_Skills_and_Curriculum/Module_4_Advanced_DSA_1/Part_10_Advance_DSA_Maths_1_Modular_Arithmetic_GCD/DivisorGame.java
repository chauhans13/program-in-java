package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_10_Advance_DSA_Maths_1_Modular_Arithmetic_GCD;
/*
Problem Description
Scooby has 3 three integers A, B, and C.

Scooby calls a positive integer special if it is divisible by B and it is divisible by C. You need to tell the number of special integers less than or equal to A.



Problem Constraints
1 <= A, B, C <= 109



Input Format
First argument is a positive integer A
Second argument is a positive integer B
Third argument is a positive integer C



Output Format
One integer corresponding to the number of special integers less than or equal to A.



Example Input
Input 1:

 A = 12
 B = 3
 C = 2
Input 2:

 A = 6
 B = 1
 C = 4


Example Output
Output 1:

 2
Output 2:

 1


Example Explanation
Explanation 1:

 The two integers divisible by 2 and 3 and less than or equal to 12 are 6,12.
Explanation 2:

 Only 4 is a positive integer less than equal to 6 which is divisible by 1 and 4.

 */
public class DivisorGame {
    public static void main(String[] args) {
        DivisorGame divisorGame = new DivisorGame();
        //int a=12,b=3,c=2; //output 2
        //int a=52503, b= 9013, c = 2254;// output = 0
        int a=81991, b= 2549, c = 7;// output = 4
        System.out.println("You need to tell the number of special integers less than or equal to A="+divisorGame.findSpecialNumber(a,b,c));
    }

    private int findSpecialNumber(int a, int b, int c) {
        int val = gcd(b,c);
        int lcm = (b*c)/val;
        int ans = a/lcm;
        return ans;

    }
    private int gcd(int a, int b){
        int C=Math.max(a,b);
        int D=Math.min(a,b);
        if(D==0){
            return C;
        }
        return gcd(D,C%D);
    }
    public class Solution {
        public int solve(int A, int B, int C) {

            //Calcute lcm
            //Use the formula:
            //Product of two numbers = HCF * LCM
            //Thus, LCM = (N1 * N2) / HCF
            //Use long to avoid integer overflow

            long lcm = (B * C) / (gcd (B, C));

            //Once LCM is found. We simply have to count
            //All the multiples that will be divisible by the LCM
            //Explicitly convert long to integer

            int count = A / (int) lcm;

            return count;
        }

        //Function to Calculate HCF

        int gcd(int A, int B) {
            if (B == 0) {
                return A;
            }

            return gcd (B, A % B);
        }
    }
}
