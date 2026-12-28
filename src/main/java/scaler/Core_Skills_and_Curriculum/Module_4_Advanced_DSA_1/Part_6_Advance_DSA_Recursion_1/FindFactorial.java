package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_6_Advance_DSA_Recursion_1;
/*
Problem Description
Write a program to find the factorial of the given number A using recursion.

Note: The factorial of a number N is defined as the product of the numbers from 1 to N.


Problem Constraints
0 <= A <= 12



Input Format
First and only argument is an integer A.



Output Format
Return an integer denoting the factorial of the number A.



Example Input
Input 1:

 A = 4
Input 2:

 A = 1


Example Output
Output 1:

 24
Output 2:

 1


Example Explanation
Explanation 1:

 Factorial of 4 = 4 * 3 * 2 * 1 = 24
Explanation 2:

 Factorial of 1 = 1
 */
public class FindFactorial {
    public static void main(String[] args) {
        FindFactorial factorial = new FindFactorial();
        int n =4;
        System.out.println("Find the factorial of number is ="+factorial.findFactoral(n));
    }

    private int findFactoral(int n) {
        if(n == 0 || n == 1)
            return 1;
        return n * findFactoral(n-1);
    }
}
