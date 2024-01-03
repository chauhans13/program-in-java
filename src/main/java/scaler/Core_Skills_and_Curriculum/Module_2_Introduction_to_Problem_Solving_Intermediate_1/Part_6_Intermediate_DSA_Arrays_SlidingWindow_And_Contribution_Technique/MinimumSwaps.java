package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_6_Intermediate_DSA_Arrays_SlidingWindow_And_Contribution_Technique;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Problem Description
 *
 * Given an array of integers A and an integer B, find and return the minimum number of swaps required to bring all the numbers less than or equal to B together.
 *
 * Note: It is possible to swap any two elements, not necessarily consecutive.
 *
 *
 *
 * Problem Constraints
 *
 * 1 <= length of the array <= 100000
 * -109 <= A[i], B <= 109
 *
 *
 *
 * Input Format
 *
 * The first argument given is the integer array A.
 * The second argument given is the integer B.
 *
 *
 *
 * Output Format
 *
 * Return the minimum number of swaps.
 *
 *
 *
 * Example Input
 *
 * Input 1:
 *
 *  A = [1, 12, 10, 3, 14, 10, 5]
 *  B = 8
 * Input 2:
 *
 *  A = [5, 17, 100, 11]
 *  B = 20
 *
 *
 * Example Output
 *
 * Output 1:
 *
 *  2
 * Output 2:
 *
 *  1
 *
 *
 * Example Explanation
 *
 * Explanation 1:
 *
 *  A = [1, 12, 10, 3, 14, 10, 5]
 *  After swapping  12 and 3, A => [1, 3, 10, 12, 14, 10, 5].
 *  After swapping  the first occurence of 10 and 5, A => [1, 3, 5, 12, 14, 10, 10].
 *  Now, all elements less than or equal to 8 are together.
 * Explanation 2:
 *
 *  A = [5, 17, 100, 11]
 *  After swapping 100 and 11, A => [5, 17, 11, 100].
 *  Now, all elements less than or equal to 20 are together.
 *
 */
public class MinimumSwaps {
    public static void main(String[] args) {
        MinimumSwaps swaps = new MinimumSwaps();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 1, 3, 4, 5));
        int number=8;
        System.out.println("findMinumuNoOfSwapsUsingSlidkingWindow="+swaps.findMinumuNoOfSwapsUsingSlidkingWindow(arr,number));
    }
    public int findMinumuNoOfSwapsUsingSlidkingWindow(ArrayList<Integer> arr, int number){
        int count =0;
        for(Integer val:arr){
            if(val<=number)
                count ++;
             }
        if(count<=1)
            return 0;
            //Window Size = total_count(As the maximum number of elements satisfying conditions cannot exceed total_count)
            //Trying to find the most elements satisfying <=B in the Window
            int less_ele = 0;
            int high_ele = 0;
            for(int i = 0; i < count; i++){
                if(arr.get(i)<=number){
                    less_ele++;
                }else{
                    high_ele++;
                }
            }
            int swaps = high_ele;
            //swaps would be the number of elements >B in the window with most elements satifying <=B.
            //Found the number of elements <=B and >B in the first Window
            //Now we traverse through all windows.
            for(int i = 1; i < arr.size()-count+1; i++){
                if(arr.get(i-1)>number){
                    high_ele--;
                }
                if(arr.get(i+count-1)>number){
                    high_ele++;
                }
                if(high_ele<swaps){
                    swaps=high_ele;
                }
            }
            return swaps;
    }

    public int solve(ArrayList<Integer> A, int B) {
        int total_count = 0;
        for(int i = 0; i < A.size(); i++){
            if(A.get(i)<=B){
                total_count++;
            }
        }
        //Window Size = total_count(As the maximum number of elements satisfying conditions cannot exceed total_count)
        //Trying to find the most elements satisfying <=B in the Window
        int less_ele = 0;
        int high_ele = 0;
        for(int i = 0; i < total_count; i++){
            if(A.get(i)<=B){
                less_ele++;
            }else{
                high_ele++;
            }
        }
        int swaps = high_ele;
        //swaps would be the number of elements >B in the window with most elements satifying <=B.
        //Found the number of elements <=B and >B in the first Window
        //Now we traverse through all windows.
        for(int i = 1; i < A.size()-total_count+1; i++){
            if(A.get(i-1)>B){
                high_ele--;
            }
            if(A.get(i+total_count-1)>B){
                high_ele++;
            }
            if(high_ele<swaps){
                swaps=high_ele;
            }
        }
        return swaps;
    }
}
