package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_9_Advance_DSA_Searching_1_BinarySearchOnArray;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. Single Element in Sorted Array
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a sorted array of integers A where every element appears twice except for one element which appears once, find and return this single element that appears only once.

Elements which are appearing twice are adjacent to each other.

NOTE: Users are expected to solve this in O(log(N)) time.



Problem Constraints

1 <= |A| <= 100000

1 <= A[i] <= 10^9



Input Format

The only argument given is the integer array A.



Output Format

Return the single element that appears only once.



Example Input

Input 1:

A = [1, 1, 7]
Input 2:

A = [2, 3, 3]


Example Output

Output 1:

 7
Output 2:

 2


Example Explanation

Explanation 1:

 7 appears once
Explanation 2:

 2 appears once
 */
public class SingleElementSortedArray {
    public static void main(String[] args) {
        SingleElementSortedArray array = new SingleElementSortedArray();

        //ArrayList<Integer> arr =  new ArrayList<>(Arrays.asList(1, 1, 7));//output 7
        //ArrayList<Integer> arr =  new ArrayList<>(Arrays.asList(5,11,11,100,100));//output 5
        ArrayList<Integer> arr =  new ArrayList<>(Arrays.asList(13,13,21,21,27,50,50,102,102,108,108,110,110,117,117,120,120,123,123,124,124,
                132,132,164,164,166,166,190,190,200,200,212,212,217,217,225,225,238,238,261,261,276,276,347,347,348,348,386,386,394,394,405,
                405,426,426,435,435,474,474,493,493));//output 27

        System.out.println("find and return this single element that appears only once="+array.FindSingleElementAppearsOnlyOnce(arr));

        System.out.println("find and return this single element that appears only once="+array.solve(arr));
    }


    public int solve(ArrayList<Integer> A) {
        int left = 0, mid = 0, right = A.size()-1;

        if(right == 0){
            return A.get(0);
        } else if(!A.get(right).equals(A.get(right-1))){
            return A.get(right);
        } else if(!A.get(left).equals(A.get(left+1))) {
            return A.get(left);
        }

        while(left <= right){
            mid = (left+right)/2;
            int curr = A.get(mid), prev = A.get(mid-1), next = A.get(mid+1);

            if(curr != prev && curr != next){
                return curr;
            }

            if(mid%2 == 0){
                if(curr == next){
                    left = mid+1;
                } else if(curr == prev){
                    right = mid-1;
                }
            } else {
                if(curr == next){
                    right = mid-1;
                } else if(curr == prev){
                    left = mid+1;
                }
            }
        }
        return -1;
    }
    private int FindSingleElementAppearsOnlyOnce(ArrayList<Integer> arr) {
        if(arr.size() == 1)
            return arr.get(0);
        else if(arr.get(0)!= arr.get(1))
            return arr.get(0);
        else if(arr.get(arr.size()-1) != arr.get(arr.size()-2))
            return arr.get(arr.size()-1);
        int low = 0;
        int high = arr.size()-1;
        while(low<=high){
            int mid = low + (high - low)/2;
            int fo = mid;
            if(arr.get(mid) != arr.get(mid -1) && arr.get(mid) != arr.get(mid +1)){
                return arr.get(mid);
            }
            else if(arr.get(mid) == arr.get(mid-1)){
                fo = mid - 1;
            }else if(arr.get(mid) == arr.get(mid + 1)){
                fo = mid;
            }
            if(fo % 2 == 0){
                low = mid + 1;
            }else {
                high = mid -1;
            }
        }
        return -1;
    }

    public int solve(int[] A) {
        int n = A.length;
        if(n == 1){
            return A[0];
        }
        if(A[0] != A[1]){
            return A[0];
        }
        if(A[n - 2] != A[n - 1]){
            return A[n - 1];
        }
        int lo = 0;
        int hi = n - 1;
        while(lo <= hi){
            int mid = (lo + hi) / 2;
            int curr = A[mid];
            int prev = A[mid - 1];
            int next = A[mid + 1];
            int fvi = mid;
            if(prev != curr && curr != next){
                return curr;
            }
            else if(curr == prev){
                fvi = mid - 1;
            }
            else if(curr == next){
                fvi = mid;
            }
            if(fvi % 2 == 0){
                lo = mid + 1;
            }
            else{
                hi = mid - 1;
            }
        }
        return - 1;
    }
}

