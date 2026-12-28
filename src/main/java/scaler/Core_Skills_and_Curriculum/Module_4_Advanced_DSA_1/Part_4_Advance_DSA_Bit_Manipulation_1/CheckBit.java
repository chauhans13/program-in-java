package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_4_Advance_DSA_Bit_Manipulation_1;

/*
Problem Description
You are given two integers A and B.
Return 1 if B-th bit in A is set
Return 0 if B-th bit in A is unset
Note:
The bit position is 0-indexed, which means that the least significant bit (LSB) has index 0.


Problem Constraints
1 <= A <= 109
0 <= B <= 30


Input Format
First argument A is an integer.
Second argument B is an integer.


Output Format
Return an integer.


Example Input
Input 1:
A = 4
B = 1
Input 2:
A = 5
B = 2


Example Output
Output 1:
0
Output 2:
1


Example Explanation
For Input 1:
Given N = 4 which is 100 in binary. The 1-st bit is unset
so we return 0
For Input 2:
Given N = 5 which is 101 in binary. The 2-nd bit is set
so we return 1
 */
public class CheckBit {
    public static void main(String[] args) {
        CheckBit bit = new CheckBit();
        int A=4;
        int B=1;
        System.out.println("Return ith bit is set or unset="+bit.checkBit(A,B));
    }

    private int checkBit(int A, int B) {
        if((A & (1<<B)) >0)
            return 1;
        return 0;
    }
}
