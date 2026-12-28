package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_6_Intermediate_DSA_Interview_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

/*
Problem Description
Given a number A, find if it is COLORFUL number or not.

If number A is a COLORFUL number return 1 else, return 0.

What is a COLORFUL Number:

A number can be broken into different consecutive sequence of digits.
The number 3245 can be broken into sequences like 3, 2, 4, 5, 32, 24, 45, 324, 245 and 3245.
This number is a COLORFUL number, since the product of every consecutive sequence of digits is different


Problem Constraints
1 <= A <= 2 * 109



Input Format
The first and only argument is an integer A.



Output Format
Return 1 if integer A is COLORFUL else return 0.



Example Input
Input 1:

 A = 23
Input 2:

 A = 236


Example Output
Output 1:

 1
Output 2:

 0


Example Explanation
Explanation 1:

 Possible Sub-sequences: [2, 3, 23] where
 2 -> 2
 3 -> 3
 23 -> 6  (product of digits)
 This number is a COLORFUL number since product of every digit of a sub-sequence are different.
Explanation 2:

 Possible Sub-sequences: [2, 3, 6, 23, 36, 236] where
 2 -> 2
 3 -> 3
 6 -> 6
 23 -> 6  (product of digits)
 36 -> 18  (product of digits)
 236 -> 36  (product of digits)
 This number is not a COLORFUL number since the product sequence 23  and sequence 6 is same.
 */
public class ColorfulNumber {
    public static void main(String[] args) {
        ColorfulNumber number = new ColorfulNumber();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList());
        //int num = 23;//colorfull
        int num = 236;//not colorfull

        System.out.println("colorfulWithoutHashset="+number.colorfulWithoutHashset(num));
        System.out.println("colorfulWithHashset="+number.colorfulWithHashset(num));

    }

    private int colorfulWithoutHashset(int A) {
        String num = String.valueOf(A);
        ArrayList<Integer> arr = new ArrayList();
        for(int i = 0; i < num.length(); i++){
            int prod = 1;
            for(int j = i; j < num.length(); j++){
                prod = prod * (num.charAt(j)-'0');
                arr.add(prod);
            }
        }

        Collections.sort(arr);
        for(int i = 0; i < arr.size()-1; i++){
            if(arr.get(i).equals(arr.get(i + 1))){
                return 0;
            }
        }
        return 1;
    }

    private int colorfulWithHashset(int A) {
        HashSet<Integer> hs = new HashSet<>();
        String num = String.valueOf(A);
        for(int i=0;i<num.length();i++){
            int prod = 1;
            for(int j=i;j<num.length();j++){
                //prod = prod * (num.charAt(j)-'0');
                prod = prod * Character.getNumericValue(num.charAt(j));
                if(hs.contains(prod))
                    return 0;
                else
                    hs.add(prod);
            }
        }
        return 1;
    }
}
