package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SumOfMaxMinArray {
    public static void main(String[] args) {
        List<Integer> A =  new ArrayList<>(Arrays.asList(-2, 1, -4, 5, 3));
        System.out.println(new SumOfMaxMinArray().sumOfMaxAndMinInArray((ArrayList<Integer>) A));
    }

    public int sumOfMaxAndMinInArray(ArrayList<Integer> A) {

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int a : A) {
            if (a > max) {
                max = a;
            }
            if (a < min) {
                min = a;
            }
        }
        return max + min;
    }
}
