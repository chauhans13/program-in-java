package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_7_AdvanceDSA_Sorting_2_QuickSort_ComparatorProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/*
Problem Description
You are given an array A of N elements. Sort the given array in increasing order of number of distinct factors of each element, i.e., element having the least number of factors should be the first to be displayed and the number having highest number of factors should be the last one. If 2 elements have same number of factors, then number with less value should come first.

Note: You cannot use any extra space


Problem Constraints
1 <= N <= 104
1 <= A[i] <= 104


Input Format
First argument A is an array of integers.


Output Format
Return an array of integers.


Example Input
Input 1:
A = [6, 8, 9]
Input 2:
A = [2, 4, 7]


Example Output
Output 1:
[9, 6, 8]
Output 2:
[2, 7, 4]


Example Explanation
For Input 1:
The number 9 has 3 factors, 6 has 4 factors and 8 has 4 factors.
For Input 2:
The number 2 has 2 factors, 7 has 2 factors and 4 has 3 factors.
 */
public class FactorsSort {

    public static void main(String[] args) {
        FactorsSort factorsSort = new FactorsSort();
        //ArrayList<Integer> arr =  new ArrayList<>(Arrays.asList(6, 8, 9));
        //output 7 13 13 37 43 26 27 28 36
        //ArrayList arr =  new ArrayList<>(Arrays.asList(36,13,13,26,37,28,27,43,7));

        //ArrayList arr =  new ArrayList<>(Arrays.asList(7,36,16,3,1,35,17)); // output = 1 3 7 17 35 16 36
        ArrayList arr =  new ArrayList<>(Arrays.asList(36,13,13,26,37,28,27,43,7)); // output = 7 13 13 37 43 26 27 28 36


        System.out.println("Return an array of integers.="+factorsSort.SortArrayIncreaseOrderBaseUponFactor(arr));
        System.out.println("Return an array of integers.="+factorsSort.solve(arr));
    }

    private ArrayList<Integer> SortArrayIncreaseOrderBaseUponFactor(ArrayList<Integer> arr) {
        arr.sort(new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b){
                   int factA = countFactor(a);
                   int factB = countFactor(b);
                   if(factA < factB)
                       return -1;
                   else if(factA>factB)
                       return 1;
                   else
                        return a-b;
            }
        });

        return arr;

    }
    public int countFactor(int number){
        int count = 0;

        for(int i=1;i*i<=number;i++){
            if(number % i == 0){
                int j = number/i;
                if(j == i){
                    count ++;
                }else{
                    count +=2;
                }
            }
        }
        return count;
    }

    public ArrayList<Integer> solve(ArrayList<Integer> A) {
        Collections.sort(A,(a, b)->{
            int factA = countFactor(a);
            int factB = countFactor(b);
            if(factA < factB)
                return -1;
            else if(factA > factB)
                return 1;
            else
                return a - b;

        });
        return A;

    }
}
