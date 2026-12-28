package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_9_Advance_DSA_Searching_1_BinarySearchOnArray;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Sorted Insert Position
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given a sorted array A of size N and a target value B.
Your task is to find the index (0-based indexing) of the target value in the array.

If the target value is present, return its index.
If the target value is not found, return the index of least element greater than equal to B.
If the target value is not found and least number greater than equal to target is also not present, return the length of array (i.e. the position where target can be placed)
Your solution should have a time complexity of O(log(N)).


Problem Constraints

1 <= N <= 105
1 <= A[i] <= 105
1 <= B <= 105



Input Format

The first argument is an integer array A of size N.
The second argument is an integer B.



Output Format

Return an integer denoting the index of target value.



Example Input

Input 1:

A = [1, 3, 5, 6]
B = 5
Input 2:

A = [1, 4, 9]
B = 3


Example Output

Output 1:

2
Output 2:

1


Example Explanation

Explanation 1:

The target value is present at index 2.
Explanation 2:

The target value should be inserted at index 1.
 */
public class SortedInsertPosition {

    public static void main(String[] args) {
        SortedInsertPosition insertPosition = new SortedInsertPosition();

       /* ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 3, 5, 6)); //output 2
        int element =  5;*/
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 4, 9)); //output 1
        int element =  3;

        System.out.println("searchInsert="+insertPosition.searchInsert(arr,element));
    }

    private int searchInsert(ArrayList<Integer> arr, int element) {
        int low = 0;
        int high = arr.size()-1;
        int leastNumber =  Integer.MAX_VALUE;
        int leastIndex = -1;
        while(low<=high){
             int mid = low + (high - low)/2;
            if(arr.get(mid) == element)
                return mid;
            else if (arr.get(mid)<element) {
                low = mid +1;
            }else{
                if(leastNumber>arr.get(mid)){
                    leastNumber = arr.get(mid);
                    leastIndex = mid;
                }
                high = mid -1;
            }

        }
        if(leastIndex<arr.size() & leastIndex>=0)
            return leastIndex;
        return arr.size();
    }
}
