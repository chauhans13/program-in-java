package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_7_AdvanceDSA_Sorting_2_QuickSort_ComparatorProblems;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;

/*
Q2. Largest Number
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description
Given an array A of non-negative integers, arrange them such that they form the largest number.

Note: The result may be very large, so you need to return a string instead of an integer.



Problem Constraints
1 <= len(A) <= 100000
0 <= A[i] <= 2*109



Input Format
The first argument is an array of integers.



Output Format
Return a string representing the largest number.



Example Input
Input 1:

 A = [3, 30, 34, 5, 9]
Input 2:

 A = [2, 3, 9, 0]


Example Output
Output 1:

 "9534330"
Output 2:

 "9320"


Example Explanation
Explanation 1:

Reorder the numbers to [9, 5, 34, 3, 30] to form the largest number.
Explanation 2:

Reorder the numbers to [9, 3, 2, 0] to form the largest number 9320.

 */
public class LargestNumber {
    public static void main(String[] args) {
        LargestNumber largestNumber = new LargestNumber();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 30, 34, 5, 9));//output  "9534330"
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(8,89));//output  "898"
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0,0,0,0,0));//output  "0"
        System.out.println("Find the Largest Number in given array="+largestNumber.findLargestNumberInArray(arr));
    }

    private String findLargestNumberInArray(ArrayList<Integer> arr) {

        arr.sort(new Comparator<Integer>(){

           public int compare(Integer a, Integer b){
                String ab =  a+""+b;
                String ba = b+""+a;
                for(int i=0;i<ab.length();i++){
                    int one = ab.toCharArray()[i] - '0';
                    int two = ba.toCharArray()[i] - '0';
                    if(one>two)
                        return -1;
                    else if(one<two)
                           return 1;
                }
                return 0;
            }
        });
        if(arr.get(0) == 0){
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.size(); i++) {
            sb.append(arr.get(i));
        }

        String result = sb.toString();
        return result;//arr.stream().map(String::valueOf).collect(Collectors.joining(""));
    }

    public String largestNumber(ArrayList<Integer> A) {
        Collections.sort(A, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b){
                return (""+b+a).compareTo(""+a+b);
            }
        });

        if(A.get(0) == 0){
            return "0";
        }

        StringBuffer ans = new StringBuffer();
        for(int a : A){
            ans.append(a);
        }
        return ans.toString();
    }

    public String test(ArrayList<Integer> A){
        Collections.sort(A,(a,b)->{
            return (""+b+a).compareTo((""+a+b));
        });
        if(A.get(0) == 0){
            return "0";
        }

        StringBuffer ans = new StringBuffer();
        for(int a : A){
            ans.append(a);
        }
        return ans.toString();
    }
}
