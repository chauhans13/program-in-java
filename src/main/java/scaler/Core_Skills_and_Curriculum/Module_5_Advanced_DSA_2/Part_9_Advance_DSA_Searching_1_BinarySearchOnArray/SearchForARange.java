package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_9_Advance_DSA_Searching_1_BinarySearchOnArray;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Search for a Range
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a sorted array of integers A (0-indexed) of size N, find the left most and the right most index of a given integer B in the array A.

Return an array of size 2, such that
          First element = Left most index of B in A
          Second element = Right most index of B in A.
If B is not found in A, return [-1, -1].

Note : Note: The time complexity of your algorithm must be O(log n)..


Problem Constraints

1 <= N <= 106
1 <= A[i], B <= 109


Input Format

The first argument given is the integer array A.
The second argument given is the integer B.


Output Format

Return the left most and right most index (0-based) of B in A as a 2-element array. If B is not found in A, return [-1, -1].


Example Input

Input 1:

 A = [5, 7, 7, 8, 8, 10]
 B = 8
Input 2:

 A = [5, 17, 100, 111]
 B = 3


Example Output

Output 1:

 [3, 4]
Output 2:

 [-1, -1]


Example Explanation

Explanation 1:

 The first occurrence of 8 in A is at index 3.
 The last occurrence of 8 in A is at index 4.
 ans = [3, 4]
Explanation 2:

 There is no occurrence of 3 in the array.
 */
public class SearchForARange {

    public static void main(String[] args) {

        SearchForARange search = new SearchForARange();
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 7, 7, 8, 8, 10)); //output  [3, 4]
        int element = 8;*/
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1)); //output  [0, 0]
        int element = 1;

        System.out.println("Find the left most and right most index (0-based) of B in A as a 2-element array="+search.searchRange(arr,element));

    }

    private ArrayList<Integer> searchRange(ArrayList<Integer> arr, int element) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(-1);
        ans.add(-1);
        ans.set(0,firstOcc(arr,element));
        ans.set(1,secondOcc(arr,element));
        return ans;

    }
    public int firstOcc(ArrayList<Integer> arr, int element){
        int begin = 0;
        int end = arr.size()-1;
        int result = -1;
        while(begin<=end) {
            int mid = begin + (end - begin)/2;
            if (arr.get(mid) == element) {
                result =  mid;
                end = mid -1;
            } else if (arr.get(mid) < element) {
                begin = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return result;

    }
    public int secondOcc(ArrayList<Integer> arr, int element){
        int begin = 0;
        int end = arr.size()-1;
        int result = -1;
        while(begin<=end) {
            int mid = begin + (end - begin)/2;
            if (arr.get(mid) == element) {
                result =  mid;
                begin = mid + 1;
            } else if (arr.get(mid) < element) {
                begin = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return result;
    }
}
