package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * Problem Description
 * Given an integer array A of size N. In one second, you can increase the value of one element by 1.
 *
 * Find the minimum time in seconds to make all elements of the array equal.
 *
 *
 * Problem Constraints
 * 1 <= N <= 1000000
 * 1 <= A[i] <= 1000
 *
 *
 * Input Format
 * First argument is an integer array A.
 *
 *
 * Output Format
 * Return an integer denoting the minimum time to make all elements equal.
 *
 *
 * Example Input
 * A = [2, 4, 1, 3, 2]
 *
 *
 * Example Output
 * 8
 *
 *
 * Example Explanation
 * We can change the array A = [4, 4, 4, 4, 4]. The time required will be 8 seconds.
 */
public class TimeToEquality {
    public static void main(String[] args) {
        List<Integer> A = new ArrayList<>(Arrays.asList(2, 4, 1, 3, 2));
        System.out.println(minTimeToEqualize((ArrayList<Integer>) A));


    }

    public static int minTimeToEqualize(ArrayList<Integer> A) {
        int max = Integer.MIN_VALUE;
        int totalTime = 0;
        for (int num : A) {
            max = Math.max(max, num);
        }
        for (int num : A) {
            totalTime += max - num;
        }
        return totalTime;
    }
}
