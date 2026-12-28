package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_12_Advance_DSA_Searching_3_BinarySearchOnAnswer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*
Q2. Aggressive cows
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Farmer John has built a new long barn with N stalls. Given an array of integers A of size N where each element of the array represents the location of the stall and an integer B which represents the number of cows.

His cows don't like this barn layout and become aggressive towards each other once put into a stall. To prevent the cows from hurting each other, John wants to assign the cows to the stalls, such that the minimum distance between any two of them is as large as possible. What is the largest minimum distance?



Problem Constraints

2 <= N <= 100000
0 <= A[i] <= 109
2 <= B <= N



Input Format

The first argument given is the integer array A.
The second argument given is the integer B.



Output Format

Return the largest minimum distance possible among the cows.



Example Input

Input 1:

A = [1, 2, 3, 4, 5]
B = 3
Input 2:

A = [1, 2]
B = 2


Example Output

Output 1:

 2
Output 2:

 1


Example Explanation

Explanation 1:

 John can assign the stalls at location 1, 3 and 5 to the 3 cows respectively. So the minimum distance will be 2.
Explanation 2:

 The minimum distance will be 1.
 */
public class AggressiveCows {
    public static void main(String[] args) {
        AggressiveCows cow = new AggressiveCows();
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));//output 2
        int cows = 3;*/
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5,17,100,11));//output 95
        int cows = 2;
        System.out.println("Return the largest minimum distance possible among the cows="+cow.findLargestMinimumDistance(arr,cows));
    }

    private int findLargestMinimumDistance(ArrayList<Integer> arr, int cows) {

        Collections.sort(arr);
        int left = 1;
        int right = arr.get(arr.size()-1) - arr.get(0);
        int ans = 1;
        while(left<=right){
            int mid = left + (right -left)/2;
            if(checkDistance(arr,cows,mid)){
                ans = mid;
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }

        return ans;
    }

    private boolean checkDistance(ArrayList<Integer> arr, int cows, int distance) {
         int cowsPlaced =1, lastPlaced  = arr.get(0);
        for(int i=1;i<arr.size();i++){
            if(arr.get(i) - lastPlaced >=distance){
                cowsPlaced ++;
                lastPlaced = arr.get(i);
            }

        }
        if(cowsPlaced>=cows){
            return true;
        }
        return false;
    }

    ////////////////////////////

    public int solve(int[] A, int B) {
        int N = A.length;
        Arrays.sort(A); // Sort the array to place cows in order
        int low = 1; // Minimum possible distance
        int high = A[N - 1] - A[0]; // Maximum possible distance between the farthest stalls
        int ans = 0; // To keep track of the largest minimum distance

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (checkIf(B, mid, A)) {
                ans = mid; // If placing is possible, try for a larger minimum distance
                low = mid + 1;
            } else {
                high = mid - 1; // If placing is not possible, reduce the minimum distance
            }
        }
        return ans;
    }

    public static boolean checkIf(int B, int maxSpace, int[] A) {
        int cowsPlaced = 1; // Place the first cow in the first stall
        int lastPlaced = A[0]; // Keep track of the position of the last placed cow

        for (int i = 1; i < A.length; i++) { // Start loop from 1 as the first cow is already placed
            if (A[i] - lastPlaced >= maxSpace) {
                cowsPlaced++;
                lastPlaced = A[i]; // Place the next cow here

                if (cowsPlaced == B) {
                    return true; // Successfully placed all cows
                }
            }
        }

        return false; // Not enough cows could be placed with at least ‘maxSpace’ distance
    }

}
