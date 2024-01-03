package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_4_Intermediate_DSA_Arrays_PrefixSum;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Problem Description
 * You are given an array A of integers of size N.
 *
 * Your task is to find the equilibrium index of the given array
 *
 * The equilibrium index of an array is an index such that the sum of elements at lower indexes is equal to the sum of elements at higher indexes.
 *
 * If there are no elements that are at lower indexes or at higher indexes, then the corresponding sum of elements is considered as 0.
 *
 * Note:
 *
 * Array indexing starts from 0.
 * If there is no equilibrium index then return -1.
 * If there are more than one equilibrium indexes then return the minimum index.
 *
 *
 * Problem Constraints
 * 1 <= N <= 105
 * -105 <= A[i] <= 105
 *
 *
 * Input Format
 * First arugment is an array A .
 *
 *
 * Output Format
 * Return the equilibrium index of the given array. If no such index is found then return -1.
 *
 *
 * Example Input
 * Input 1:
 * A = [-7, 1, 5, 2, -4, 3, 0]
 * Input 2:
 *
 * A = [1, 2, 3]
 *
 *
 * Example Output
 * Output 1:
 * 3
 * Output 2:
 *
 * -1
 *
 *
 * Example Explanation
 * Explanation 1:
 * i   Sum of elements at lower indexes    Sum of elements at higher indexes
 * 0                   0                                   7
 * 1                  -7                                   6
 * 2                  -6                                   1
 * 3                  -1                                  -1
 * 4                   1                                   3
 * 5                  -3                                   0
 * 6                   0                                   0
 *
 * 3 is an equilibrium index, because:
 * A[0] + A[1] + A[2] = A[4] + A[5] + A[6]
 * Explanation 1:
 *
 * i   Sum of elements at lower indexes    Sum of elements at higher indexes
 * 0                   0                                   5
 * 1                   1                                   3
 * 2                   3                                   0
 * Thus, there is no such index.
 */
public class EquilibriumIndexOfArray {

    public static void main(String[] args) {
        EquilibriumIndexOfArray e = new EquilibriumIndexOfArray();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3)); // output = 0 not found
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-7, 1, 5, 2, -4, 3, 0)); // output = 3 count

        System.out.println("Count of Equilibrium Index="+e.calculcateEquilibriumCount(arr));
    }

    private int calculcateEquilibriumCount(ArrayList<Integer> arr) {
        int count =0;
        long sumOfLowerIndex = 0;
        long sumOfHigherIndex = 0;
        ArrayList<Long> preFix = calculatePrefixElement(arr);
        for(int i=0;i<arr.size();i++){
            if(i ==0){
                sumOfLowerIndex = 0;
                sumOfHigherIndex = preFix.get(preFix.size()-1) - preFix.get(i);
            }else{
                sumOfLowerIndex = preFix.get(i-1);
                sumOfHigherIndex = preFix.get(preFix.size()-1) - preFix.get(i);
            }
            if(sumOfLowerIndex  == sumOfHigherIndex) {
                count++;
                return i;
            }
        }

        return -1;//count==0?-1:count;
    }

    private ArrayList<Long> calculatePrefixElement(ArrayList<Integer> arr) {
        ArrayList<Long> prefix = new ArrayList<>();
        prefix.add(Long.valueOf(arr.get(0)));
        for(int i=1; i<arr.size();i++){
            prefix.add(prefix.get(i-1)+arr.get(i));
        }
        return prefix;
    }
}
