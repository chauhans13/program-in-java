package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_1_Advance_DSA_3_Maths_Combinatorics_Basics;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Pascal Triangle
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Write a program to print the pascal triangle up to A rows.









Problem Constraints

1 <= A <= 25











Input Format

The first argument is an integer A.









Output Format


Return a 2D array consisting of A rows whose each row contains A integers.








Example Input

Input 1:








A = 3
Input 2:


A = 5








Example Output

Output 1:








1 0 0
1 1 0
1 2 1
Output 2:

1 0 0 0 0
1 1 0 0 0
1 2 1 0 0
1 3 3 1 0
1 4 6 4 1









Example Explanation

Explanation 1:

Row 1 = 1 0 0
Row 2 = 1C0 1C1 0 = 1 1 0
Row 3 = 2C0 2C1 2C2 = 1 2 1
 */
public class Pascal_Triangle {
    public static void main(String[] args) {
        Pascal_Triangle pascalTriangle = new Pascal_Triangle();
        int input=3;
        System.out.println("Return a 2D array consisting of A rows whose each row contains A integers=");
        pascalTriangle.print2DArray(pascalTriangle.createPascalTriangle(input));
    }

    private int[][] createPascalTriangle(int input) {
        int[][] arr = new int[input][input];
        for(int i=0;i<input;i++){
            for(int j=0;j<=i;j++){
                if(i==j || j==0){
                    arr[i][j] = 1;
                }else {
                    arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
                }
            }
        }
        return arr;
    }

    public void print2DArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
