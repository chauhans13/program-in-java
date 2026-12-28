package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_1_Advance_DSA_3_Heaps_Introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*
Q2. Build a Heap
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an array A of N integers, convert that array into a min heap and return the array.

NOTE: A min heap is a binary tree where every node has a value less than or equal to its children.



Problem Constraints

1 ≤ N ≤ 105

0 ≤ A[i] ≤ 109



Input Format

First and only argument of input contains a single integer array A of length N.



Output Format

Return the reordered array A such that it forms a min heap.



Example Input

Input:

A = [5, 13, -2, 11, 27, 31, 0, 19]


Example Output

Output:

A = [-2, 5, 0, 13, 11, 19, 27, 31]


Example Explanation

One possible Heap is

                -2
               /    \
             5       0
            / \    /  \
          13  11  19   27
          /
        31

It can be seen that each parent has a value smaller than its children. Hence it is a Valid Heap.

The Heap in the Array format is [-2, 5, 0, 13, 11, 19, 27, 31].

Some more possible heaps are  [-2, 0, 5, 13, 11, 27, 19, 31], [-2, 5, 0, 11, 27, 13, 19, 31], etc.
You can return any possible Valid Heap Structure.
 */
public class BuildHeap {
    public static void main(String[] args) {
        BuildHeap buildHeap = new BuildHeap();
        int[] arr = {5, 13, -2, 11, 27, 31, 0, 19};
        //int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Return an integer denoting the minimum cost to connect these ropes into one rope.");
        System.out.println(buildHeap.buildHeap(arr));
    }

    private int[] buildHeap(int[] arr) {
        for(int i=(arr.length-2)/2;i>=0;i--) {
            heapify(arr,i);
        }
        return arr;
    }

    private void heapify(int[] arr, int idx) {
        int n = arr.length;
        while(idx < n){
            int leftChild  = 2 * idx +1;
            int rightChild = 2 * idx +2;
            int minIdx = idx;
            if(leftChild< n && arr[leftChild]< arr[minIdx]){
                minIdx = leftChild;
            }
            if(rightChild < n && arr[rightChild] < arr[minIdx]){
                minIdx = rightChild;
            }
            if(idx !=minIdx){
                //Collections.swap(arr,arr[minIdx],arr[idx]);
                int tmp = arr[minIdx];
                arr[minIdx] = arr[idx];
                arr[idx] = tmp;
                idx = minIdx;
            }else {
                break;
            }

        }

    }

}
