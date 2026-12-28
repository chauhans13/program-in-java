package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_9_Advance_DSA_Searching_1_BinarySearchOnArray;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q4. Find a peak element
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an array of integers A, find and return the peak element in it.
An array element is considered a peak if it is not smaller than its neighbors. For corner elements, we need to consider only one neighbor.

NOTE:

It is guaranteed that the array contains only a single peak element.
Users are expected to solve this in O(log(N)) time. The array may contain duplicate elements.


Problem Constraints

1 <= |A| <= 100000

1 <= A[i] <= 109



Input Format

The only argument given is the integer array A.



Output Format

Return the peak element.



Example Input

Input 1:

A = [1, 2, 3, 4, 5]
Input 2:

A = [5, 17, 100, 11]




Example Output

Output 1:


 5
Output 2:

 100


Example Explanation

Explanation 1:

 5 is the peak.
Explanation 2:

 100 is the peak.
 */
public class FindPeakElement {
    public static void main(String[] args) {
        FindPeakElement element = new FindPeakElement();

        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));//output 5
       // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 17, 100, 11));//output 100
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,1000000000,1000000000));//output 100
        System.out.println("Find the Greatest element in log n in given array="+element.findMaxElement(arr));
    }

    private int findMaxElement(ArrayList<Integer> arr) {
        int left = 1;
        int right = arr.size()-2;
        int n = arr.size();
        if(arr.size()==1){
            return arr.get(0);
        }
        if(arr.get(0)>arr.get(1)){
            return arr.get(0);
        }
        if(arr.get(n-1)>=arr.get(n-2)){
            return arr.get(n-1);
        }
        int mid = 0;
        while (left<=right){
            mid = (left+right)/2;
            if(arr.get(mid)>arr.get(mid -1) && arr.get(mid)>arr.get(mid +1))
                return arr.get(mid);
            else if (arr.get(mid)>arr.get(mid -1) && arr.get(mid)<arr.get(mid +1)) {
                left = mid +1;
            }else
                right = mid -1;
        }
        return -1;
    }
}
