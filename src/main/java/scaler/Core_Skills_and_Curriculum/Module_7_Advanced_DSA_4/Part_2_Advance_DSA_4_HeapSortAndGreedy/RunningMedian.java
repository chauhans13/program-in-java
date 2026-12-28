package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_2_Advance_DSA_4_HeapSortAndGreedy;

import java.util.*;

/*
Q1. Running Median
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Flipkart is currently dealing with the difficulty of precisely estimating and displaying the expected delivery time for orders to a specific pin code. The existing method relies on historical delivery time data for that pin code, using the median value as the expected delivery time. As the order history expands with new entries, Flipkart aims to enhance this process by dynamically updating the expected delivery time whenever a new delivery time is added. The objective is to find the expected delivery time after each new element is incorporated into the list of delivery times. End Goal: With every addition of new delivery time, requirement is to find the median value.

Why Median ? The median is calculated because it provides a more robust measure of the expected delivery time The median is less sensitive to outliers or extreme values than the mean. In the context of delivery times, this is crucial because occasional delays or unusually fast deliveries (outliers) can skew the mean significantly, leading to inaccurate estimations.


Given an array of integers, A denoting the delivery times for each order. New arrays of integer B and C are formed, each time a new delivery data is encountered, append it at the end of B and append the median of array B at the end of C. Your task is to find and return the array C.

NOTE:

If the number of elements is N in B and N is odd, then consider the median as B[N/2] ( B must be in sorted order).
If the number of elements is N in B and N is even, then consider the median as B[N/2-1]. ( B must be in sorted order).



Problem Constraints

1 <= length of the array <= 100000
1 <= A[i] <= 109



Input Format

The only argument given is the integer array A.



Output Format

Return an integer array C, C[i] denotes the median of the first i delivery times.



Example Input

Input 1:

 A = [1, 2, 5, 4, 3]
Input 2:

 A = [5, 17, 100, 11]




Example Output

Output 1:

 [1, 1, 2, 2, 3]
Output 2:

 [5, 5, 17, 11]




Example Explanation

Explanation 1:



 Delivery Times      median
 [1]                   1
 [1, 2]                1
 [1, 2, 5]             2
 [1, 2, 5, 4]          2
 [1, 2, 5, 4, 3]       3
Explanation 2:

 Delivery Times     median
 [5]                  5
 [5, 17]              5
 [5, 17, 100]         17
 [5, 17, 100, 11]     11
 */
public class RunningMedian {
    public static void main(String[] args) {
        RunningMedian median = new RunningMedian();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 5, 4, 3));
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 17, 100, 11));
        System.out.println("Return an integer array C, C[i] denotes the median of the first i delivery times.");
        System.out.println(median.findTheMedian(arr));
    }

    private ArrayList<Integer> findTheMedian(ArrayList<Integer> arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        maxHeap.add(arr.get(0));
        ans.add(arr.get(0));
        for(int i=1;i<arr.size();i++){
            if(!maxHeap.isEmpty() && arr.get(i)<maxHeap.peek()){
                maxHeap.add(arr.get(i));
            }else{
                minHeap.add(arr.get(i));
            }
            if(Math.abs(maxHeap.size() - minHeap.size()) >1){
                balance(maxHeap,minHeap);
            }
            if(!minHeap.isEmpty() && !maxHeap.isEmpty()){
                if(i%2==0){
                    ans.add(maxHeap.size()>minHeap.size()? maxHeap.peek() : minHeap.peek());
                }else {
                    ans.add(maxHeap.peek());
                }
            }
           /* if(maxHeap.size()>minHeap.size()){
                ans.add(maxHeap.peek());
            } else if (minHeap.size()>maxHeap.size()) {
                ans.add(minHeap.peek());
            }else{
                ans.add((maxHeap.peek() + minHeap.peek())/2);
            }*/
        }

        return ans;
    }

    private void balance(PriorityQueue<Integer> maxHeap, PriorityQueue<Integer> minHeap) {
        if(maxHeap.size()>minHeap.size()){
            minHeap.add(maxHeap.remove());
        }else{
            maxHeap.add(minHeap.remove());
        }
    }
}
