package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_5_Advance_DSA_Hashing_1_Introduction;

import java.util.*;

/*
Q2. Count distinct elements
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given an array A of N integers, return the number of unique elements in the array.


Problem Constraints
1 <= N <= 105
1 <= A[i] <= 109


Input Format
First argument A is an array of integers.


Output Format
Return an integer.


Example Input
Input 1:
A = [3, 4, 3, 6, 6]
Input 2:
A = [3, 3, 3, 9, 0, 1, 0]


Example Output
Output 1:
3
Output 2:
4


Example Explanation
For Input 1:
The distinct elements of the array are 3, 4 and 6.
For Input 2:
The distinct elements of the array are 3, 9, 0 and 1.
 */
public class CountDistinctElements {
    public static void main(String[] args) {
        CountDistinctElements query = new CountDistinctElements();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 3, 3, 9, 0, 1, 0));
        // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 4, 3, 6, 6));

        System.out.println("Return distinct element="+query.countDistinctElements(arr));
    }

    private int countDistinctElements(ArrayList<Integer> arr) {
       Set<Integer> set = new HashSet<>();

        for(Integer n:arr){
           set.add(n);
        }
        return set.size();
    }
}
