package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_7_AdvanceDSA_Sorting_2_QuickSort_ComparatorProblems;

import java.util.ArrayList;
import java.util.Arrays;

/*
Quick Sort
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description
Given an integer array A, sort the array using Quick Sort.


Problem Constraints
1 <= |A| <= 105
1 <= A[i] <= 109


Input Format
First argument is an integer array A.


Output Format
Return the sorted array.


Example Input
Input 1:-
A = [1, 4, 10, 2, 1, 5]
Input 2:-
A = [3, 7, 1]


Example Output
Output 1:-
[1, 1, 2, 4, 5, 10]
Output 2:-
[1, 3, 7]


Example Explanation
Explanation 1 and 2:
Return the sorted array.
 */
public class QuickSort {

    public static void main(String[] args) {
        QuickSort quickSort = new QuickSort();

        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 4, 10, 2, 1, 5));
        int[] A = {1, 4, 10, 2, 1, 5};
        System.out.println("Sort the element using Quick Sort="+quickSort.quickSort(arr,0,arr.size()-1));

        System.out.println("Using Array Sort the element using Quick Sort="+quickSort.quickSortUsingArray(A, 0, A.length - 1));
    }

    private ArrayList<Integer> quickSort(ArrayList<Integer> arr,int l,int h) {
        if(l>=h) return arr;
        int pi = partitionUsingLomuto(arr,l,h);
        quickSort(arr,l,pi-1);
        quickSort(arr,pi+1,h);

        return arr;
    }
    public int partitionUsingLomuto(ArrayList<Integer> arr, int start, int end){
    int pivot = arr.get(end);
     int i = start;
     int j = start;
     while(i<=end){
         if(arr.get(i)>pivot)
             i++;
         else {
             swap(arr, i, j);
             i++;
             j++;
         }
     }
    return j-1;
    }

    public int partitionUsinghoares(ArrayList<Integer> arr, int start, int end){
        int pivot = arr.get(start);
        int left = start + 1;
        int right = end;

        while(left <= right){
            if(arr.get(left) <= pivot){
                left++;
            }else if(arr.get(right) > pivot){
                right--;
            }else{
                swap(arr, left, right);
                left++;
                right--;
            }
        }
        swap(arr, start, right);
        return right;
    }

    public  void swap(ArrayList<Integer> arr, int i, int j){
        int tmp = arr.get(i);
        arr.set(i,arr.get(j));
        arr.set(j,tmp);
    }


    ////////////////////using array

    public static int[] quickSortUsingArray(int[] A, int start, int end){
        if (start >= end) return A;
        int idx = partition(A, start, end);
        quickSortUsingArray(A, start, idx - 1);
        quickSortUsingArray(A, idx + 1, end);
        return A;
    }

    public static int partition(int[] A, int start, int end){
        int pivot = A[start];
        int left = start + 1;
        int right = end;

        while(left <= right){
            if(A[left] <= pivot){
                left++;
            }else if(A[right] > pivot){
                right--;
            }else{
                swap(A, left, right);
                left++;
                right--;
            }
        }
        swap(A, start, right);
        return right;
    }

    public static void swap(int[] A, int i, int j){
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}
