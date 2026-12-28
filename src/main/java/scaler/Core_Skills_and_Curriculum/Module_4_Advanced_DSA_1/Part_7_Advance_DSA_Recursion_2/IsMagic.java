package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_7_Advance_DSA_Recursion_2;
/*
Q2. Is magic?
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given a number A, check if it is a magic number or not.

A number is said to be a magic number if the sum of its digits is calculated till a single digit recursively by adding the sum of the digits after every addition. If the single digit comes out to be 1, then the number is a magic number.



Problem Constraints
1 <= A <= 109



Input Format
The first and only argument is an integer A.



Output Format
Return an 1 if the given number is magic else return 0.



Example Input
Input 1:

 A = 83557
Input 2:

 A = 1291


Example Output
Output 1:

 1
Output 2:

 0


Example Explanation
Explanation 1:

 Sum of digits of (83557) = 28
 Sum of digits of (28) = 10
 Sum of digits of (10) = 1.
 Single digit is 1, so it's a magic number. Return 1.
Explanation 2:

 Sum of digits of (1291) = 13
 Sum of digits of (13) = 4
 Single digit is not 1, so it's not a magic number. Return 0.
 */
public class IsMagic {
    public static void main(String[] args) {
        IsMagic isMagic = new IsMagic();
        int n = 83557;
        System.out.println("Return an 1 if the given number is magic else return 0="+isMagic.isMagic(n));

    }

    private int isMagic(int n) {
        if(n==1)
            return 1;
        if(n!=1 && n%10==n)
            return 0;
        int sum =0;
        int currentNumber = n;
       while(currentNumber > 0){
            sum +=currentNumber%10;
           currentNumber=currentNumber/10;
       }
      return  isMagic(sum);
    }

}
