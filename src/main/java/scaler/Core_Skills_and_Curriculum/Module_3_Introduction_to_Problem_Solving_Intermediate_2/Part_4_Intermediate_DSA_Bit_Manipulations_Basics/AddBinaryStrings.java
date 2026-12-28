package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_4_Intermediate_DSA_Bit_Manipulations_Basics;
/*
Problem Description
Given two binary strings A and B. Return their sum (also a binary string).


Problem Constraints
1 <= length of A <= 105

1 <= length of B <= 105

A and B are binary strings



Input Format
The two argument A and B are binary strings.



Output Format
Return a binary string denoting the sum of A and B



Example Input
Input 1:
A = "100"
B = "11"
Input 2:
A = "110"
B = "10"


Example Output
Output 1:
"111"
Output 2:
"1000"


Example Explanation
For Input 1:
The sum of 100 and 11 is 111.
For Input 2:

The sum of 110 and 10 is 1000.
 */
public class AddBinaryStrings {
    public static void main(String[] args) {
        String A = "1011";
        String B = "1101";

        String sum = addBinary(A, B);

        System.out.println("Sum of " + A + " and " + B + " is: " + sum);
    }
    public static String addBinary(String A, String B) {
        StringBuilder result = new StringBuilder();
        int carry = 0;
        int i = A.length() - 1;
        int j = B.length() - 1;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum += A.charAt(i--) - '0';
            }
            if (j >= 0) {
                sum += B.charAt(j--) - '0';
            }
            result.insert(0, sum % 2);
            carry = sum / 2;
        }
        return result.toString();
    }

}
