package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_5_Advance_DSA_Bit_Manipulation_2;

import java.util.Arrays;
import java.util.Collections;

/*
Problem Description
Given an array of positive integers A, two integers appear only once, and all the other integers appear twice.
Find the two integers that appear only once.

Note: Return the two numbers in ascending order.


Problem Constraints
2 <= |A| <= 100000
1 <= A[i] <= 109



Input Format
The first argument is an array of integers of size N.



Output Format
Return an array of two integers that appear only once.



Example Input
Input 1:
A = [1, 2, 3, 1, 2, 4]
Input 2:

A = [1, 2]


Example Output
Output 1:
[3, 4]
Output 2:

[1, 2]


Example Explanation
Explanation 1:
3 and 4 appear only once.
Explanation 2:

1 and 2 appear only once.
 */
public class SingleNumberIII {
    public static void main(String[] args) {
        SingleNumberIII numberIII = new SingleNumberIII();
        int[] arr = {1, 2, 3, 1, 2, 4};
        System.out.println("Return an array of two integers that appear only once="+Arrays.toString(numberIII.findTwoIntegers(arr)));
    }

    private int[] findTwoIntegers(int[] arr) {
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum ^=arr[i];
        }
        int bit =0;
        for(int i=0;i<32;i++){
            if(checkBit(sum,i)) {
                bit = 1 << i;
                break;
            }

        }
        int firstNumber =0;
        int secondNumber =0;
        for(int i=0;i<arr.length;i++){
            if((arr[i] & bit)!=0){
                firstNumber ^=arr[i];
            }
            else {
                secondNumber = secondNumber ^arr[i];
            }
        }
        int[] sortedArray = new int[]{firstNumber, secondNumber};
        Arrays.sort(sortedArray);
        return sortedArray;
    }

    private boolean checkBit(int n, int bit) {
        if((n & (1<<bit)) == 0)
            return false;
        return true;
    }
}
