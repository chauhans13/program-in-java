package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_7_Advance_DSA_Recursion_2;
/*
Q3. Kth Symbol - Hard
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
On the first row, we write a 0. Now in every subsequent row, we look at the previous row and replace each occurrence of 0 with 01, and each occurrence of 1 with 10.

Given row number A and index B, return the Bth indexed symbol in row A. (The values of B are 0-indexed.).



Problem Constraints
1 <= A <= 105

0 <= B <= min(2A - 1 - 1 , 1018)



Input Format
First argument is an integer A.

Second argument is an integer B.



Output Format
Return an integer denoting the Bth indexed symbol in row A.



Example Input
Input 1:

 A = 3
 B = 0
Input 2:

 A = 4
 B = 4


Example Output
Output 1:

 0
Output 2:

 1


Example Explanation
Explanation 1:

 Row 1: 0
 Row 2: 01
 Row 3: 0110
Explanation 2:

 Row 1: 0
 Row 2: 01
 Row 3: 0110
 Row 4: 01101001
 */
public class KthSymbolHard {
    public static void main(String[] args) {
        KthSymbolHard k = new KthSymbolHard();
        int A = 3;
        int B =0;
        System.out.println("Return an integer denoting the Bth indexed symbol in row A="+k.findBthIndexInRow(A,B));
    }

    private int findBthIndexInRow(int A, int B) {
        if(B==0)
            return 0;
        if(B%2==0)
            return findBthIndexInRow(A-1, B/2);
          return 1-findBthIndexInRow(A-1, B/2);
    }

    public int calculate(int A, long B, boolean val){
        if(A == 0){
            return (val) ? 1 : 0;
        }
        long a = (long)Math.pow(2, A-1);
        if(B > a){
            return calculate(A-1, B-a, !val);
        } else {
            return calculate(A-1, B, val);
        }
    }
}
