package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_3_Intermediate_DSA_Sorting_Basics;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
Problem Description
Find the Bth smallest element in given array A .

NOTE: Users should try to solve it in less than equal to B swaps.



Problem Constraints
1 <= |A| <= 100000

1 <= B <= min(|A|, 500)

1 <= A[i] <= 109



Input Format
The first argument is an integer array A.

The second argument is integer B.



Output Format
Return the Bth smallest element in given array.



Example Input
Input 1:

A = [2, 1, 4, 3, 2]
B = 3
Input 2:

A = [1, 2]
B = 2


Example Output
Output 1:

 2
Output 2:

 2


Example Explanation
Explanation 1:

 3rd element after sorting is 2.
Explanation 2:

 2nd element after sorting is 2.
 */
public class KthSmallestElement {
    public static void main(String[] args) {

        KthSmallestElement smallestElement = new KthSmallestElement();


         // output 2
        /*List<Integer> arr = new ArrayList<>(Arrays.asList(2, 1, 4, 3, 2));
        int index = 3;*/
        // output 2
        List<Integer> arr = new ArrayList<>(Arrays.asList(1,2));
        int index = 2;
        // output 17
        /*List<Integer> arr = new ArrayList<>(Arrays.asList(8,16,80,55,32,8,38,40,65,18,15,45,50,38,54,52,23,74,81,42,28,16,66,35,91,36,44,9,85,58,59,49,75,20,87,60,17,11,39,62,20,17,46,26,81,92));
        int index = 9;*/
        System.out.println("Calculate the minimum cost to remove all elements from the array="+smallestElement.kthsmallest(arr,index));
    }

    private int kthsmallest(List<Integer> arr,int index) {
       Collections.sort(arr);
       return arr.get(index-1);
    }
}
