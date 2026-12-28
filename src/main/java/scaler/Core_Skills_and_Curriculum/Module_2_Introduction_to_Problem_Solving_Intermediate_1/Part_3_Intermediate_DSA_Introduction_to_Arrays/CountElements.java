package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_3_Intermediate_DSA_Introduction_to_Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Problem Description
Given an array A of N integers.
Count the number of elements that have at least 1 elements greater than itself.


Problem Constraints
1 <= N <= 105
1 <= A[i] <= 109


Input Format
First and only argument is an array of integers A.


Output Format
Return the count of elements.


Example Input
Input 1:
A = [3, 1, 2]
Input 2:
A = [5, 5, 3]


Example Output
Output 1:
2
Output 2:
1
 */
public class CountElements {

    public static void main(String[] args) {
        List<Integer> A = new ArrayList<>(Arrays.asList(3, 3, 2));
        System.out.println("countTheNumberOfElementAtLeastGreaterThanItself="+new CountElements().countTheNumberOfElementAtLeastGreaterThanItself((ArrayList<Integer>) A ));
        System.out.println("countTheNumberOfElementIsLeastGreaterThanItself="+new CountElements().countTheNumberOfElementIsLeastGreaterThanItself((ArrayList<Integer>) A ));
    }
    public int countTheNumberOfElementAtLeastGreaterThanItself(ArrayList<Integer> A){
        int count = 0;
        int size = A.size();
        for (int i = 0; i < size; i++) {
            int current = A.get(i);
            boolean foundGreater = false;
            for (int j = 0; j < size; j++) {
                if (i != j && A.get(j) > current) {
                    foundGreater = true;
                    break;
                }
            }
            if (foundGreater) {
                count++;
            }
        }

        return count;
    }

    public int countTheNumberOfElementIsLeastGreaterThanItself(ArrayList<Integer> A){
        int count = 0;
       int maxValue = Integer.MIN_VALUE;
       for(int num:A){
           maxValue = Math.max(maxValue,num);
       }
       for(int num:A){
           if(maxValue - num !=0)
               count++;
       }

        return count;
    }
}
