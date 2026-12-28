package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_16_Advance_DSA_4_mandatory_Context;
/*
given array of A and size N
your task to find teh equilibrimum index of the given array
the equilibrium index of an array is an index such that the sum of eleemtn at lower indexes is equal to the sum of element at higher indexes. if no eleemnt that at lower indexes or at higher indexes then correponding sum of element s is 0
A = [-7,1,5,2,-4,3,0]
output: 3
A = [1,2,3]
output = -1
 */
public class EquilibriumIndex {
    public static int findEquilibriumIndex(int[] A) {
        int totalSum = 0;
        int leftSum = 0;

        // Calculate the total sum of the array
        for (int num : A) {
            totalSum += num;
        }

        // Iterate through the array and check for equilibrium index
        for (int i = 0; i < A.length; i++) {
            // Right sum = totalSum - leftSum - A[i]
            if (leftSum == (totalSum - leftSum - A[i])) {
                return i;
            }
            leftSum += A[i];  // Update left sum
        }

        return -1;  // No equilibrium index found
    }

    public static void main(String[] args) {
        int[] A1 = {-7, 1, 5, 2, -4, 3, 0};
        int[] A2 = {1, 2, 3};

        System.out.println("Equilibrium index of A1: " + findEquilibriumIndex(A1)); // Output: 3
        System.out.println("Equilibrium index of A2: " + findEquilibriumIndex(A2)); // Output: -1
    }
}
