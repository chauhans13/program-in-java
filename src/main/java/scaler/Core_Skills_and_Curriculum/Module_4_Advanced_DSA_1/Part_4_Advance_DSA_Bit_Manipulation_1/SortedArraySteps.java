package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_4_Advance_DSA_Bit_Manipulation_1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SortedArraySteps {

    public static int minStepsToSorted(int[] A) {
        int n = A.length;
        int[] sortedA = Arrays.copyOf(A, n);
        Arrays.sort(sortedA);

        for (int i = 0; i < n; i++) {
            int[] rotatedA = rotateArray(A, i);
            if (Arrays.equals(rotatedA, sortedA)) {
                if(n==2)
                    return 1;
                return i;//(i+1)%n
            }
        }

        return -1; // Not possible
    }

    private static int[] rotateArray(int[] A, int steps) {
        int n = A.length;
        int[] rotatedA = new int[n];
        for (int i = 0; i < n; i++) {
            rotatedA[(i + steps) % n] = A[i];
        }
        return rotatedA;
    }

    /*public static int minStepsToSorted(int[] A) {
        int n = A.length;
        int[] sortedA = Arrays.copyOf(A,n);
        Arrays.sort(sortedA);
        for(int i=0;i<n;i++){
           // int[] rotatedA = rotationArray(A,i);
            if(Arrays.equals(rotationArray(A,i),sortedA)){
                return (i+1)%n;
            }
        }
        return -1;
    }
    public static int[] rotationArray(int[] A, int L){
        int R = A.length-1;
        while(L<R){
            int temp = A[L];
            A[L] = A[R];
            A[R] = temp;
            L++;
            R--;
        }
        return A;
    }*/
    public static int[] sum(int[] A){
        int n = A.length;
        int[] sumArray = new int[n];
        int preSum =0;
        for(int i=0;i<n;i++){
            int sum =0;
            for(int k=i+1;k<n;k++){
                sum += A[k];
            }
            if(i ==0)
                sumArray[i] = sum;
            else
                sumArray[i] = Math.abs(preSum -sum);
            preSum +=A[i];
        }
        return sumArray;
    }
    public static int[] sum_opt(int[] A){
        int n = A.length;
        int[] sumArray = new int[n];
        int preSum =A[0];
        int sum =0;
        for(int i=1;i<n;i++){
            sum += A[i];
           /* if(i ==0)
                sumArray[i] = sum;
            else*/
                sumArray[i-1] = Math.abs(preSum -sum);
            preSum +=A[i];
        }
        return sumArray;
    }

    public static int findUniqueElement(int[] nums) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Count the frequency of each element
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Find the first unique element
        for (int num : nums) {
            if (frequencyMap.get(num) == 1) {
                return num;
            }
        }

        // If no unique element is found, return -1 or throw an exception
        return -1; // or throw new RuntimeException("No unique element found");
    }
    public static void main(String[] args) {
        int[] A1 = {2, 5, 1};
        System.out.println("Min steps to sorted array for A1: " + Arrays.toString(sum_opt(A1)));

        //int[] A2 = {2, 1, 9, 9};
        /*int[] A2 = {7, 10};
        System.out.println("Min steps to sorted array for A2: " + minStepsToSorted(A2));*/
    }
}
