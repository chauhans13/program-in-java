package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_3_Intermediate_DSA_Sorting_Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
Problem Description
Given an integer array A of size N. Return 1 if the array can be arranged to form an arithmetic progression, otherwise return 0.

A sequence of numbers is called an arithmetic progression if the difference between any two consecutive elements is the same.

Problem Constraints
2 <= N <= 105
-109 <= A[i] <= 109

Input Format
The first and only argument is an integer array A of size N.

Output Format
Return 1 if the array can be rearranged to form an arithmetic progression, otherwise return 0.

Example Input
Input 1:
 A = [3, 5, 1]
Input 2:

 A = [2, 4, 1]
 */
public class ArithmeticProgression {
    public static void main(String[] args) {

        ArithmeticProgression ap = new ArithmeticProgression();
        //List<Integer> arr = new ArrayList<>(Arrays.asList(3, 5, 1));
       List<Integer> arr = new ArrayList<>(Arrays.asList(2, 4, 1));
        System.out.println("Calculate the minimum cost to remove all elements from the array="+ap.rangedToFormArithmeticProgression(arr));
    }

    private int rangedToFormArithmeticProgression(List<Integer> arr) {
        int isAP = 1;
        Collections.sort(arr);
        int diff = arr.get(1) - arr.get(0);
        for(int i=2;i<arr.size();i++){
            if(arr.get(i)-arr.get(i-1)!=diff){
                isAP=0;
            }
        }
        return isAP;
    }
}
