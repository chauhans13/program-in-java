package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_7_AdvanceDSA_Sorting_2_QuickSort_ComparatorProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*
 Wave Array
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description
Given an array of integers A, sort the array into a wave-like array and return it.
In other words, arrange the elements into a sequence such that

a1 >= a2 <= a3 >= a4 <= a5.....
NOTE: If multiple answers are possible, return the lexicographically smallest one.



Problem Constraints
1 <= len(A) <= 106
0 <= A[i] <= 106



Input Format
The first argument is an integer array A.



Output Format
Return an array arranged in the sequence as described.



Example Input
Input 1:

A = [1, 2, 3, 4]
Input 2:

A = [1, 2]


Example Output
Output 1:

[2, 1, 4, 3]
Output 2:

[2, 1]


Example Explanation
Explanation 1:

One possible answer : [2, 1, 4, 3]
Another possible answer : [4, 1, 3, 2]
First answer is lexicographically smallest. So, return [2, 1, 4, 3].
Explanation 1:

Only possible answer is [2, 1].
 */
public class WaveArray {

    public static void main(String[] args) {
        WaveArray waveArray = new WaveArray();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4));//output  [2, 1, 4, 3].
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5,1,3,2,4));//output  [2 1 4 3 5].
        System.out.println("Return the lexicographically smallest="+waveArray.lexicographicallySmallest(arr));
    }

    private ArrayList<Integer> lexicographicallySmallest(ArrayList<Integer> arr) {

        Collections.sort(arr,(a,b)->{
            return Integer.compare(a,b);
        });
        for(int i=0;i<arr.size()-1;i+=2){
            int tmp = arr.get(i);
            arr.set(i,arr.get(i+1));
            arr.set(i+1,tmp);
        }
        return arr;
    }

}
