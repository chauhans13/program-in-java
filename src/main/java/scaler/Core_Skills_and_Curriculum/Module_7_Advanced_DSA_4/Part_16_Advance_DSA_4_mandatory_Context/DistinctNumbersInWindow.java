package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_16_Advance_DSA_4_mandatory_Context;

import java.util.*;
/*
you are given array of N integers A1,A2....An and an integer B. return the count of distinct numbers in all the windows of size B.
formally return an array of size N-B+1 where ith element in this array contains number of distinct element in sequence Ai,Ai+1... Ai+B-1.

A=[1,2,1,3,4,3]
B = 3
output=[2,3,3,2]
A = [1,1,2,2]
B = 1
output : [1,1,1,1]
 */
public class DistinctNumbersInWindow {
    public static ArrayList<Integer> countDistinctNumbers(int[] A, int B) {
        ArrayList<Integer> result = new ArrayList<>();
        if (B > A.length) {
            return result;  // Return empty list if window size is greater than array size
        }

        // HashMap to store the frequency of elements in the current window
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        // Initialize the first window
        for (int i = 0; i < B; i++) {
            frequencyMap.put(A[i], frequencyMap.getOrDefault(A[i], 0) + 1);
        }
        result.add(frequencyMap.size());  // Add the count of distinct elements in the first window

        // Slide the window from left to right
        for (int i = B; i < A.length; i++) {
            // Remove the leftmost element of the previous window
            int leftElement = A[i - B];
            if (frequencyMap.get(leftElement) == 1) {
                frequencyMap.remove(leftElement);
            } else {
                frequencyMap.put(leftElement, frequencyMap.get(leftElement) - 1);
            }

            // Add the new element in the current window
            int newElement = A[i];
            frequencyMap.put(newElement, frequencyMap.getOrDefault(newElement, 0) + 1);

            // Add the count of distinct elements to the result
            result.add(frequencyMap.size());
        }

        return result;
    }

    public static void main(String[] args) {
        int[] A1 = {1, 2, 1, 3, 4, 3};
        int B1 = 3;
        System.out.println("Output for A1: " + countDistinctNumbers(A1, B1)); // Output: [2, 3, 3, 2]

        int[] A2 = {1, 1, 2, 2};
        int B2 = 1;
        System.out.println("Output for A2: " + countDistinctNumbers(A2, B2)); // Output: [1, 1, 1, 1]
    }
}
