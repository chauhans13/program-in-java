package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_7_Advance_DSA_Recursion_2;
/*
Problem Description
Implement pow(A, B) % C.
In other words, given A, B and C, Find (AB % C).
Note: The remainders on division cannot be negative. In other words, make sure the answer you return is non-negative.


Problem Constraints
-109 <= A <= 109
0 <= B <= 109
1 <= C <= 109


Input Format
Given three integers A, B, C.


Output Format
Return an integer.


Example Input
Input 1:
A = 2
B = 3
C = 3
Input 2:
A = 3
B = 3
C = 1


Example Output
Output 1:
2
Output 2:
0


Example Explanation
Explanation 1:
23 % 3 = 8 % 3 = 2
Explanation 2:
33 % 1 = 27 % 1 = 0
 */
public class ImplementPowerFunction {
    public static void main(String[] args) {
        ImplementPowerFunction power = new ImplementPowerFunction();
        //int a=2,b=3,c=3;//2
        //int a=3,b=3,c=1;//0
        int a=-1,b=1,c=20;//19
        System.out.println(""+power.pow(a,b,c));
        //System.out.println(-1/20);
    }

    private int pow(int a, int b, int c) {
        long ans = power(a, b, c);
        ans = (ans % c + c ) % c;
        return (int) ans;
    }

 private long power(int a, int b, int c){
     if(a == 0)
         return 0;
     else if(b ==0)
         return 1;
     long temp = pow(a, b/2, c);
     temp = (temp * temp) %c;
     if(b % 2 ==0)
         return temp;
     else
         return  (a %c * temp) %c;
 }
}
