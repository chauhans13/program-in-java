package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_12_Advance_DSA_DSA_Maths_3_PrimeNumbers;
/*
Q1. Lucky Numbers
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
A lucky number is a number that has exactly 2 distinct prime divisors.

You are given a number A, and you need to determine the count of lucky numbers between the range 1 to A (both inclusive).



Problem Constraints
1 <= A <= 50000



Input Format
The first and only argument is an integer A.



Output Format
Return an integer i.e the count of lucky numbers between 1 and A, both inclusive.



Example Input
Input 1:

 A = 8
Input 2:

 A = 12


Example Output
Output 1:

 1
Output 2:

 3


Example Explanation
Explanation 1:

 Between [1, 8] there is only 1 lucky number i.e 6.
 6 has 2 distinct prime factors i.e 2 and 3.
Explanation 2:

 Between [1, 12] there are 3 lucky number: 6, 10 and 12.
 */
public class LuckyNumbers {
    public static void main(String[] args) {
        LuckyNumbers luckyNumbers = new LuckyNumbers();

        int A = 12;
        System.out.println("Return an integer i.e the count of lucky numbers between 1 and A, both inclusive="+luckyNumbers.findLuckNumber(A));
    }

    private int findLuckNumber(int A) {
        int ans = 0;
        int[] spf = new int[A+1];
        for(int i = 2; i <= A; i++){
            if(spf[i] == 0){
                for(int j = i + i; j <= A; j += i){
                    spf[j] = spf[j] + 1;
                }
            }
        }
        // count lucky nums
        for(int i = 0; i < spf.length; i++){
            if(spf[i] == 2){
                ans++;
            }
        }
        return ans;
    }
}
