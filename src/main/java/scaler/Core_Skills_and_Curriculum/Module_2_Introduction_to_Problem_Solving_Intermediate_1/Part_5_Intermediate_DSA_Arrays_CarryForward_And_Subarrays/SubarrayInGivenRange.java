package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_5_Intermediate_DSA_Arrays_CarryForward_And_Subarrays;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
Given an array A of length N, return the subarray from B to C.


Problem Constraints
1 <= N <= 105

1 <= A[i] <= 109

0 <= B <= C < N



Input Format
The first argument A is an array of integers

The remaining argument B and C are integers.



Output Format
Return a subarray


Example Input
Input 1:
A = [4, 3, 2, 6]
B = 1
C = 3
Input 2:

A = [4, 2, 2]
B = 0
C = 1


Example Output
Output 1:
[3, 2, 6]
Output 2:

[4, 2]


Example Explanation
Explanation 1:
The subarray of A from 1 to 3 is [3, 2, 6].
Explanation 2:
The subarray of A from 0 to 1 is [4, 2].
 */

//====================== General All subarray
/*
Problem Description
You are given an array A of N integers.
Return a 2D array consisting of all the subarrays of the array

Note : The order of the subarrays in the resulting 2D array does not matter.


Problem Constraints
1 <= N <= 100
1 <= A[i] <= 105


Input Format
First argument A is an array of integers.


Output Format
Return a 2D array of integers in any order.


Example Input
Input 1:
A = [1, 2, 3]
Input 2:
A = [5, 2, 1, 4]


Example Output
Output 1:
[[1], [1, 2], [1, 2, 3], [2], [2, 3], [3]]
Output 2:
[[1 ], [1 4 ], [2 ], [2 1 ], [2 1 4 ], [4 ], [5 ], [5 2 ], [5 2 1 ], [5 2 1 4 ] ]


Example Explanation
For Input 1:
All the subarrays of the array are returned. There are a total of 6 subarrays.
For Input 2:
All the subarrays of the array are returned. There are a total of 10 subarrays.
 */
public class SubarrayInGivenRange {

    public static void main(String[] args) {
        SubarrayInGivenRange subArrray = new SubarrayInGivenRange();
       // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(4, 3, 2, 6));
        int lowerIndex = 1;
        int higherIndex = 3;
        // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 6, 1, 6, 9));
       // System.out.println("Find Subarray In Given Range="+subArrray.findSubarrayInGivenRange(arr,lowerIndex,higherIndex));
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3));
        subArrray.printAllSubarray(arr);
        //System.out.println("Find Subarray In Given Range="+subArrray.findAllSubarray(arr));
       subArrray.bruteforseSumAllSubarray(arr);
        //subArrray.prefixSumAllSubarray(arr);
        subArrray.carryForwadSumAllSubarray(arr);
        subArrray.carryForwadTotalOFAllSubarray(arr);
    }
    private ArrayList<Integer> findSubarrayInGivenRange(ArrayList<Integer> arr, int lowerIndex, int higherIndex) {
        ArrayList<Integer> subArray = new ArrayList<>();

        for(int i=lowerIndex;i<=higherIndex;i++){
                    subArray.add(arr.get(i));
                }
             return subArray;
    }

    private ArrayList<ArrayList<Integer>> findAllSubarray(ArrayList<Integer> arr) {
        ArrayList<ArrayList<Integer>> subArray = new ArrayList<>();
        ArrayList<Integer> array = null;
        for(int i=0;i<arr.size();i++){

            for(int j=i;j<arr.size();j++){
                array = new ArrayList<>();
                for( int k=i;k<=j;k++) {
                   array.add(arr.get(k));
               }
                subArray.add(array);
            }

        }

        return subArray;
    }

    private void printAllSubarray(ArrayList<Integer> arr) {
        for(int i=0;i<arr.size();i++){
            System.out.println(i);
             for(int j=i+1;j<arr.size();j++){
                 System.out.println(i+" "+j);
                }
            }

    }
    private void bruteforseSumAllSubarray(ArrayList<Integer> arr) {
        ArrayList<ArrayList<Integer>> subArray = new ArrayList<>();
        ArrayList<Integer> array = null;
        for(int i=0;i<arr.size();i++){

            for(int j=i;j<arr.size();j++){
                array = new ArrayList<>();
                int sum = 0;
                for( int k=i;k<=j;k++) {
                    array.add(arr.get(k));
                    sum +=arr.get(k);
                }
                System.out.println("bruteforseSumAllSubarray="+sum);
            }

        }

    }

    private void prefixSumAllSubarray(ArrayList<Integer> arr) {
        ArrayList<ArrayList<Integer>> subArray = new ArrayList<>();
        ArrayList<Integer> prefix = calculatePrefixElement(arr);
        for(int i=0;i<arr.size();i++){
            for(int j=i;j<arr.size();j++){
                prefix = new ArrayList<>();
                int sum = 0;
                if( i==0)
                    sum = prefix.get(j);
                else
                    sum = prefix.get(j) - prefix.get(i-1);
                System.out.println("prefixSumAllSubarray of subArray="+sum);
            }

        }

    }
    private ArrayList<Integer> calculatePrefixElement(ArrayList<Integer> arr) {
        ArrayList<Integer> prefix = new ArrayList<>();
        prefix.add(Integer.valueOf(arr.get(0)));
        for(int i=1; i<arr.size();i++){
            prefix.add(prefix.get(i-1)+arr.get(i));
        }
        return prefix;
    }

    private void carryForwadSumAllSubarray(ArrayList<Integer> arr) {
        for(int i=0;i<arr.size();i++){
            int sum = 0;
            for(int j=i;j<arr.size();j++){
                 sum += arr.get(j);
                System.out.println("carryForwadSumAllSubarray of subArray="+sum);
            }

        }

    }

    private void carryForwadTotalOFAllSubarray(ArrayList<Integer> arr) {
       int allTotal=0;
        for(int i=0;i<arr.size();i++){
            int sum = 0;
            for(int j=i;j<arr.size();j++){
                sum += arr.get(j);
                allTotal +=sum;

            }

        }
        System.out.println("carryForwadTotalOFAllSubarray of subArray="+allTotal);
    }
}
