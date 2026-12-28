package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_1_Advance_DSA_3_Heaps_Introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*
Q3. Heap Queries
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You have an empty min heap. You are given an array A consisting of N queries. Let P denote A[i][0] and Q denote A[i][1]. There are two types of queries:

P = 1, Q = -1 : Pop the minimum element from the heap.
P = 2, 1 <= Q <= 109 : Insert Q into the heap.

Return an integer array containing the answer for all the extract min operation. If the size of heap is 0, then extract min should return -1.



Problem Constraints

1 <= N <= 105

1 <= A[i][0] <= 2

1 <= A[i][1] <= 109 or A[i][1] = -1



Input Format

The only argument A is a 2D integer array



Output Format

Return an integer array



Example Input

Input 1:

A = [[1, -1], [2, 2], [2, 1], [1, -1]]
Input 2:

A = [[2, 5], [2, 3], [2, 1], [1, -1], [1, -1]]


Example Output

Output 1:

[-1, 1]
Output 2:

[1, 3]


Example Explanation

Explanation 1:

For the first extract operation the heap is empty so it gives -1. For the second extract operation the heap contains the elements 2 and 1. Extract min returns the element 1.
Explanation 2:

The heap contains the elements 5, 3 and 1. The first extract min operation gets the element 1 and the second operation gets the element 3.
 */
public class HeapQueries {
    public static void main(String[] args) {
        HeapQueries queries = new HeapQueries();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                                                    new ArrayList<>(Arrays.asList(1,-1)),
                                                    new ArrayList<>(Arrays.asList(2,2)),
                                                    new ArrayList<>(Arrays.asList(2,1)),
                                                    new ArrayList<>(Arrays.asList(1,-1))
                                                    ));

        System.out.println("Return an integer array containing the answer for all the extract min operation. If the size of heap is 0, then extract min should return -1.");
        System.out.println(queries.findElements(arr));
    }

    private ArrayList<Integer> findElements(ArrayList<ArrayList<Integer>> arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        ArrayList<Integer> heap = new ArrayList<>();
        for(int i=0;i<arr.size();i++){
            if(arr.get(i).get(1) == -1) {
                if(heap.size() >0) {
                    ans.add(heap.get(0));
                    if(heap.size()>1) {
                        int tmp = heap.get(0);
                        heap.set(0, heap.get(heap.size()-1));
                        heap.set(heap.size() - 1, tmp);
                        heap.remove(heap.size() - 1);
                        heapify(heap, 0);
                    }
                }
                else
                    ans.add(-1);
            }else
                buildHeap(heap,arr.get(i).get(1));
        }

        return ans;
    }

    private void heapify(ArrayList<Integer> heap, int idx) {
        int n = heap.size();
        while (idx<n){
            int lci = 2*idx+1;
            int rci = 2*idx+2;
            int minIdx = idx;
            if(lci < n && heap.get(lci)<heap.get(minIdx)){
                minIdx = lci;
            }
            if(rci < n && heap.get(rci)<heap.get(minIdx)){
               minIdx = rci;
            }
            if(minIdx!=idx){
                int tmp = heap.get(minIdx);
                heap.set(minIdx, heap.get(idx));
                heap.set(idx,tmp);
                idx = minIdx;
            }else {
                break;
            }
        }
    }

    private void buildHeap(ArrayList<Integer> heap, Integer val) {
        heap.add(val);
        int idx = heap.size()-1;
        while(idx>0){
            int pi = (idx-1)/2;
            if(heap.get(pi)>heap.get(idx)){
                //Collections.swap(heap,heap.get(pi),heap.get(idx));
                int tmp = heap.get(pi);
                heap.set(pi,heap.get(idx));
                heap.set(idx,tmp);
                idx = pi;
            }
            else{
                break;
            }
        }
    }
}
