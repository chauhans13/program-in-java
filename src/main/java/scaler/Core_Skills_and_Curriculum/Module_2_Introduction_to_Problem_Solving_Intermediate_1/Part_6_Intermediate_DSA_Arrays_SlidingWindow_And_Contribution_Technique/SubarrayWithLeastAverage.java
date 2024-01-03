package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_6_Intermediate_DSA_Arrays_SlidingWindow_And_Contribution_Technique;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Problem Description
 * Given an array A of size N, find the subarray of size B with the least average.
 *
 *
 *
 * Problem Constraints
 * 1 <= B <= N <= 105
 * -105 <= A[i] <= 105
 *
 *
 * Input Format
 * First argument contains an array A of integers of size N.
 * Second argument contains integer B.
 *
 *
 * Output Format
 * Return the index of the first element of the subarray of size B that has least average.
 * Array indexing starts from 0.
 *
 *
 * Example Input
 * Input 1:
 * A = [3, 7, 90, 20, 10, 50, 40]
 * B = 3
 * Input 2:
 *
 * A = [3, 7, 5, 20, -10, 0, 12]
 * B = 2
 *
 *
 * Example Output
 * Output 1:
 * 3
 * Output 2:
 *
 * 4
 *
 *
 * Example Explanation
 * Explanation 1:
 * Subarray between indexes 3 and 5
 * The subarray {20, 10, 50} has the least average
 * among all subarrays of size 3.
 * Explanation 2:
 *
 *  Subarray between [4, 5] has minimum average
 */
public class SubarrayWithLeastAverage {
    public static void main(String[] args) {
        SubarrayWithLeastAverage avg = new SubarrayWithLeastAverage();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList());
        int sizeOfSubarray = 3;
        System.out.println("Prefix -->Return the index of the first element of the subarray of size B that has least average="+avg.subarrayWithGivenSumAndLengthUsingPrefix(arr,sizeOfSubarray));
        System.out.println("Carray Forwad -->Return the index of the first element of the subarray of size B that has least average="+avg.subarrayWithGivenSumAndLengthUsingCarryForward(arr,sizeOfSubarray));

    }
    public int subarrayWithGivenSumAndLengthUsingPrefix(ArrayList<Integer> arr, int len) {
        int index =0;

        return index;
    }

    public int subarrayWithGivenSumAndLengthUsingCarryForward(ArrayList<Integer> arr, int len) {
        int index =0;

        return index;
    }
}
