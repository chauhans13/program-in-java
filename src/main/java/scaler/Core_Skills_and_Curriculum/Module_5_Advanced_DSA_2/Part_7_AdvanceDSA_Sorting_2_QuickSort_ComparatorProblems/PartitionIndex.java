package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_7_AdvanceDSA_Sorting_2_QuickSort_ComparatorProblems;
/*
Partition Index
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an integer array A of length N, considering the last element as pivot p, rearrange the elements such that for all i:

if A[i] < p then it should be present on left side of the partition
if A[i] > p then it should be present on right side of the partition
Rearrange the given array as well as return the partition index.

Note: All elements are distinct



Problem Constraints
1 ≤ N ≤ 105

1 ≤ A[i] ≤ 109



Input Format
The only input argument is the given vector A.



Output Format
Return the partition index as well as rearrange the input array to satisfy the given conditions.



Example Input
Input:

A = [6, 2, 0, 4, 5]


Example Output

Output:

 Valid
A possible solution can be:
A = [2, 0, 4, 5, 6] and partitionIndex = 3


Example Explanation
Explanation:

 The rearrangement is valid because every element in [0, 2] index range is less than the pivot element, and every element in [3, 4] index range is greater than the pivot element.
 */
public class PartitionIndex {

    public static void main(String[] args) {
      PartitionIndex index = new PartitionIndex();
      int[] A = {6, 2, 0, 4, 5};
        System.out.println("Partitions pivot is ="+index.partition(A));
    }

    public int partition_l(int[] A) {
        if(A.length<=1)
            return 0;
        return partitions(A, 0, A.length - 1);
    }
    public static int partitions(int[] A, int start, int end){
        int pivot = A[start];
        int left = start;
        int right = start;

        while(left <= end){
            if(A[left] >= pivot){
                left++;
            }else{
                swap(A, left, right);
                left++;
                right++;
            }
        }
        return right-1;
    }
    public static void swap(int[] A, int i, int j){
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }


    ///////////////////////

    public int partition(int[] A) {
        int N = A.length;
        if (N <= 1) {
            return 0;
        }

        int pivot = A[N - 1];
        int partitionIndex = 0;

        for (int i = 0; i < N - 1; i++) {
            if (A[i] < pivot) {
                int temp = A[i];
                A[i] = A[partitionIndex];
                A[partitionIndex] = temp;
                partitionIndex++;
            }
        }
        int temp = A[partitionIndex];
        A[partitionIndex] = A[N - 1];
        A[N - 1] = temp;

        return partitionIndex;
    }
}



