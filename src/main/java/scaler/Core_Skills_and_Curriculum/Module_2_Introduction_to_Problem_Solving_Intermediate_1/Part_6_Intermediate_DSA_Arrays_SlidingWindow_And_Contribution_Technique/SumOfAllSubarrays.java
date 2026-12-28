package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_6_Intermediate_DSA_Arrays_SlidingWindow_And_Contribution_Technique;

import java.util.ArrayList;
import java.util.Arrays;

/*
You are given an integer array A of length N.
You have to find the sum of all subarray sums of A.
More formally, a subarray is defined as a contiguous part of an array which we can obtain by deleting zero or more elements from either end of the array.
A subarray sum denotes the sum of all the elements of that subarray.

Note : Be careful of integer overflow issues while calculations. Use appropriate datatypes.



Problem Constraints
1 <= N <= 105
1 <= Ai <= 10 4


Input Format
The first argument is the integer array A.


Output Format
Return a single integer denoting the sum of all subarray sums of the given array.


Example Input
Input 1:
A = [1, 2, 3]
Input 2:

A = [2, 1, 3]


Example Output
Output 1:
20
Output 2:

19


Example Explanation
Explanation 1:
The different subarrays for the given array are: [1], [2], [3], [1, 2], [2, 3], [1, 2, 3].
Their sums are: 1 + 2 + 3 + 3 + 5 + 6 = 20
Explanation 2:

The different subarrays for the given array are: [2], [1], [3], [2, 1], [1, 3], [2, 1, 3].
Their sums are: 2 + 1 + 3 + 3 + 4 + 6 = 19
 */
public class SumOfAllSubarrays {
    public static void main(String[] args) {
        SumOfAllSubarrays sum = new SumOfAllSubarrays();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3));
       // ArrayList<Long> arr = new ArrayList<>(Arrays.asList(2l, 1l, 3l));
        //System.out.println("carryForwadTotalOFAllSubarray="+sum.carryForwadTotalOFAllSubarray(arr));
        //System.out.println("contributeTechinueTotalOFAllSubarray="+sum.contributeTechinueTotalOFAllSubarray(arr));
        System.out.println("contributeTechinueTotalOFAllSubarray="+sum.contributeTechinueTotalOFAllSubarray_1(arr));
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-1, 1));
     //   System.out.println("contributeTechinueTotalOFAllSubarray="+sum.contributeTechinueSumOFAllSubarray(arr));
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

    private Long carryForwadTotalOFAllSubarray(ArrayList<Long> arr) {
        long allTotal=0;
        for(int i=0;i<arr.size();i++){
            long sum = 0;
            for(int j=i;j<arr.size();j++){
                sum += arr.get(j);
                allTotal +=sum;

            }

        }
        //System.out.println("carryForwadTotalOFAllSubarray of subArray="+allTotal);
        return allTotal;
    }

    private Long contributeTechinueTotalOFAllSubarray(ArrayList<Integer> arr) {
        Long allTotal=0l;
        int n = arr.size();
        for(int i=0;i<arr.size();i++){
            long subarryValueOccurent = (i + 1) * (n - i);
            int val =  arr.get(i);
            allTotal = allTotal + (val * subarryValueOccurent);
        }
        return allTotal;
    }
    private Long contributeTechinueTotalOFAllSubarray_1(ArrayList<Integer> arr) {
        long allTotal=0;
        for(int i=0;i<arr.size();i++){
            allTotal += arr.get(i) * ((long)(i + 1) * (long)(arr.size() - i));
        }
        return allTotal;
    }
    private int contributeTechinueSumOFAllSubarray(ArrayList<Integer> arr) {
        Long allTotal=0l;
        int n = arr.size();
        for(int i=0;i<arr.size();i++){
            long subarryValueOccurent = (i + 1) * (n - i);
            long val =  Long.valueOf(arr.get(i));
            //allTotal = allTotal + (val * subarryValueOccurent);
            if((subarryValueOccurent * val) == 0)
                return 1;

        }

        return 0;
    }


    public long subarraySum(int[] A) {
        int n = A.length;
        long ans = 0;
        for(int i = 0; i < n; i++){
            ans = ans + (long)A[i] * (i + 1) * (n - i);
        }
        return ans;
    }
}
