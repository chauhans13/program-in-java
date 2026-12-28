package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_3_Intermediate_DSA_Introduction_to_Arrays;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] array = {19, 81, 2, 41, 61, 59, 28, 69, 76, 88};
        
        // Sort the array
        Arrays.sort(array);

        // Initialize an array to store the pairs
        List<List<Integer>> pairs = new ArrayList<>();

        // Create pairs by pairing the largest with the smallest, second largest with second smallest, and so on
        int left = 0, right = array.length - 1;
        while (left < right) {
            List<Integer> pair = new ArrayList<>();
            pair.add(array[left]);
            pair.add(array[right]);
            pairs.add(pair);
            left++;
            right--;
        }

        // Calculate the sums of each pair and find the max sum
        int maxSum = Integer.MIN_VALUE;
        List<Integer> maxSumPair = new ArrayList<>();
        for (List<Integer> pair : pairs) {
            int sum = pair.get(0) + pair.get(1);
            if (sum > maxSum) {
                maxSum = sum;
                maxSumPair = pair;
            }
        }

        // Output the pairs and the pair with the maximum sum
        System.out.println("Pairs:");
        for (List<Integer> pair : pairs) {
            System.out.println(pair.get(0) + " " + pair.get(1));
        }
        
        System.out.println("\nPair with maximum sum: " + maxSumPair.get(0) + " " + maxSumPair.get(1) + " (Sum: " + maxSum + ")");
    }
}
