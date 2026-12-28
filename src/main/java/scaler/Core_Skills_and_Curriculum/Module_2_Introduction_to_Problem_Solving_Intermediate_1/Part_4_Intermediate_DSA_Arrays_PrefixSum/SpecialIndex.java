package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_4_Intermediate_DSA_Arrays_PrefixSum;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Given an array, arr[] of size N, the task is to find the count of array indices such that removing an element from these indices makes the sum of even-indexed and odd-indexed array elements equal.

Problem Constraints
1 <= N <= 105
-105 <= A[i] <= 105
Sum of all elements of A <= 109

Input Format
First argument contains an array A of integers of size N

Output Format
Return the count of array indices such that removing an element from these indices makes the sum of even-indexed and odd-indexed array elements equal.

Example Input
Input 1:
A = [2, 1, 6, 4]
Input 2:

A = [1, 1, 1]

Example Output
Output 1:
1
Output 2:
3

Example Explanation
Explanation 1:
Removing arr[1] from the array modifies arr[] to { 2, 6, 4 } such that, arr[0] + arr[2] = arr[1].
Therefore, the required output is 1.
Explanation 2:

Removing arr[0] from the given array modifies arr[] to { 1, 1 } such that arr[0] = arr[1]
Removing arr[1] from the given array modifies arr[] to { 1, 1 } such that arr[0] = arr[1]
Removing arr[2] from the given array modifies arr[] to { 1, 1 } such that arr[0] = arr[1]
Therefore, the required output is 3.
 */
public class SpecialIndex {

    public static void main(String[] args) {

        SpecialIndex specialIndex = new SpecialIndex();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 1, 6, 4));
       // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 1, 1));
        //System.out.println("Special Count (Even Index and old index is sum equal)="+specialIndex.calculateSpecialSum(arr));
        System.out.println("calculateSpecialIndex (Count of Even Index sum and old index sum is)="+specialIndex.calculateSpecialIndex(arr));
    }

    public int calculateSpecialIndex(ArrayList<Integer> arr){
        int specialIndexCount = 0;
        if(arr.size() ==1)
            return specialIndexCount;
        ArrayList<Long> pf_even = new ArrayList<>();
        pf_even.add(0, Long.valueOf(arr.get(0)));
        ArrayList<Long> pf_odd = new ArrayList<>();
        pf_odd.add(0,0l);
        for(int i=1;i<arr.size();i++){
            if(i%2==0){
                pf_even.add(i,pf_even.get(i-1) + arr.get(i));
                pf_odd.add(i,pf_odd.get(i-1));
            }else{
                pf_even.add(i,pf_even.get(i-1));
                pf_odd.add(i,pf_odd.get(i-1) + arr.get(i));
            }
        }

        long sum_of_odd = 0;
        long sum_of_even = 0;
        for(int i=0;i<arr.size();i++){
            if(i == 0){
               sum_of_even =   (pf_odd.get(pf_odd.size()-1) - pf_odd.get(i));
               sum_of_odd  =  (pf_even.get(pf_even.size()-1) - pf_even.get(i));
            }else {
                sum_of_even = (pf_even.get(i-1) + (pf_odd.get(pf_odd.size()-1) - pf_odd.get(i)));
                sum_of_odd  =  (pf_odd.get(i-1) + (pf_even.get(pf_even.size()-1) - pf_even.get(i)));
            }
            if(sum_of_odd == sum_of_even)
                specialIndexCount ++;
        }
        return specialIndexCount;
    }
    public int calculateSpecialSum(ArrayList<Integer> arr){
        if(arr.size() ==1)
            return 1;
        if(arr.size() == 2)
            return 0;
        int count = 0;
        ArrayList<Long> oldPrefixSum = new ArrayList<>();
        ArrayList<Long> evenPrefixSum = new ArrayList<>();
        evenPrefixSum.add(Long.valueOf(arr.get(0)));
        evenPrefixSum.add(evenPrefixSum.get(evenPrefixSum.size() - 1));
        oldPrefixSum.add(0L);
        oldPrefixSum.add(Long.valueOf(arr.get(1)));
        for(int i=2;i<arr.size();i++) {
            int val = arr.get(i);
            if (i % 2 == 0) {
                evenPrefixSum.add(evenPrefixSum.get(i - 1) + val);
                oldPrefixSum.add(oldPrefixSum.get(i - 1));
            }else if(i % 2 == 1) {
                oldPrefixSum.add(oldPrefixSum.get(i - 1) + val);
                evenPrefixSum.add(evenPrefixSum.get(i - 1));
            }
        }
        for(int i=0; i<arr.size();i++) {
            int oldCount = 0;
            int evenCount = 0;
            if(i == 0){
                oldCount = (int) (evenPrefixSum.get(evenPrefixSum.size() -1) - evenPrefixSum.get(i));
                evenCount = (int) (oldPrefixSum.get(oldPrefixSum.size() -1) - oldPrefixSum.get(i));
            }else {
                oldCount = (int) (oldPrefixSum.get(i -1) + (evenPrefixSum.get(evenPrefixSum.size() -1) - evenPrefixSum.get(i)));
                evenCount = (int) (evenPrefixSum.get(i - 1) + (oldPrefixSum.get(oldPrefixSum.size() -1) - oldPrefixSum.get(i)));
            }
            if(oldCount == evenCount)
                count ++;
        }
        return count;
    }
    public ArrayList<Long> calculatePrefixSum(ArrayList<Integer> arr, String type){
        ArrayList<Long> prefixSum = new ArrayList<>();
        if(type.equals("OLD")){
            prefixSum.add(Long.valueOf(0));
            prefixSum.add(Long.valueOf(arr.get(1)));
        } if(type.equals("EVEN")) {
            prefixSum.add(Long.valueOf(arr.get(0)));
        }
            for(int i=1;i<arr.size();i++) {
                int val = arr.get(i);
                if (type.equals("EVEN") &&  i % 2 == 1) {
                    val = 0;
                }else if(type.equals("OLD") && i % 2 == 0)
                    val = 0;
                prefixSum.add(prefixSum.get(i - 1) + val);
            }
        return prefixSum;
    }


    /**
     * with help
     */

    private int cntIndexesToMakeBalance(int arr[], int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2)
            return 0;
        int sumEven = 0;
        int sumOdd = 0;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                sumEven += arr[i];
            }
            else {
                sumOdd += arr[i];
            }
        }
        int currOdd = 0;
        int currEven = arr[0];
        int res = 0;
        int newEvenSum = 0;
        int newOddSum = 0;
        for (int i = 1; i < n - 1; i++) {
            if (i % 2 == 1) {
                currOdd += arr[i];
                newEvenSum = currEven + sumOdd  - currOdd;
                newOddSum = currOdd + sumEven - currEven - arr[i];
            }
            else {
                currEven += arr[i];
                newOddSum = currOdd + sumEven - currEven;
                newEvenSum = currEven + sumOdd - currOdd - arr[i];
            }
            if (newEvenSum == newOddSum) {
                res++;
            }
        }
        if (sumOdd == sumEven - arr[0]) {
            res++;
        }
        if (n % 2 == 1) {
            if (sumOdd == sumEven - arr[n - 1]) {
                res++;
            }
        }
        else {
            if (sumEven == sumOdd - arr[n - 1]) {
                res++;
            }
        }
        return res;
    }

    public int solve(int[] A) {
        int n = A.length;
        return cntIndexesToMakeBalance(A, n);
    }
}
