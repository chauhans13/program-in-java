package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem Description
 * Given an array A and an integer B. A pair(i, j) in the array is a good pair if i != j and (A[i] + A[j] == B). Check if any good pair exist or not.
 *
 *
 *
 * Problem Constraints
 * 1 <= A.size() <= 104
 *
 * 1 <= A[i] <= 109
 *
 * 1 <= B <= 109
 *
 *
 *
 * Input Format
 * First argument is an integer array A.
 *
 * Second argument is an integer B.
 *
 *
 *
 * Output Format
 * Return 1 if good pair exist otherwise return 0.
 *
 *
 *
 * Example Input
 * Input 1:
 *
 * A = [1,2,3,4]
 * B = 7
 * Input 2:
 *
 * A = [1,2,4]
 * B = 4
 * Input 3:
 *
 * A = [1,2,2]
 * B = 4
 *
 *
 * Example Output
 * Output 1:
 *
 * 1
 * Output 2:
 *
 * 0
 * Output 3:
 *
 * 1
 */
public class PairSum {

    public static void main(String[] args) {
        List<Integer> A =  new ArrayList<>(Arrays.asList(510827,351151,96897,925335,299818,192489,456948,44720,510589,598577));
        int B = 808099;

       // List<Integer> A =  new ArrayList<>(Arrays.asList(1,2,4));
      //  int B = 4;
        System.out.println(new PairSum().pairSum((ArrayList<Integer>) A,B));
    }

    public int pairSum(ArrayList<Integer> A, int B) {
        int i =0;
        while(i <A.size()) {
             for (int j = i+1; j < A.size(); j++) {
                if (A.get(i) + A.get(j) == B)
                    return 1;
            }
             i++;
        }
        return 0;

    }
}
