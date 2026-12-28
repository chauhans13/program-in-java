package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_11_Advance_DSA_Searching_2_BinarySearchProblems;
/*
Q1. Square Root of Integer
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an integer A. Compute and return the square root of A.
If A is not a perfect square, return floor(sqrt(A)).

NOTE:
   The value of A*A can cross the range of Integer.
   Do not use the sqrt function from the standard library.
   Users are expected to solve this in O(log(A)) time.


Problem Constraints

0 <= A <= 109


Input Format

The first and only argument given is the integer A.


Output Format

Return floor(sqrt(A))


Example Input

Input 1:

 11
Input 2:

 9


Example Output

Output 1:

 3
Output 2:

 3


Example Explanation

Explanation 1:
When A = 11 , square root of A = 3.316. It is not a perfect square so we return the floor which is 3.
Explanatino 2:
When A = 9 which is a perfect square of 3, so we return 3.
 */
public class SquareRootInteger {

    public static void main(String[] args) {
        SquareRootInteger rootInteger = new SquareRootInteger();
        //int number = 11;
        int number = 2147483647; //output = 46340
        System.out.println("Find floor(sqrt(A))="+ rootInteger.sqrt(number));
    }

    private int sqrt(int number) {
        if(number == 0)
            return 0;
        int left = 1;
        int right = number;
        long ans = 1;
        while(left<=right){
            long mid = left + (right-left)/2;
            if(mid * mid <=number){
                ans = mid;
                 left =(int) mid + 1;
            }else {
                right = (int)mid - 1;
            }
        }
        return (int)ans;
    }
}
