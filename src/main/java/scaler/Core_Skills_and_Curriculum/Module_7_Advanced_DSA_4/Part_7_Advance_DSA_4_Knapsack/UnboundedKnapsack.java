package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_7_Advance_DSA_4_Knapsack;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. Unbounded Knapsack
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a knapsack weight A and a set of items with certain value B[i] and weight C[i], we need to calculate maximum amount that could fit in this quantity.

This is different from classical Knapsack problem, here we are allowed to use unlimited number of instances of an item.



Problem Constraints

1 <= A <= 1000

1 <= |B| <= 1000

1 <= B[i] <= 1000

1 <= C[i] <= 1000



Input Format

First argument is the Weight of knapsack A

Second argument is the vector of values B

Third argument is the vector of weights C



Output Format

Return the maximum value that fills the knapsack completely



Example Input

Input 1:

A = 10
B = [5]
C = [10]
Input 2:

A = 10
B = [6, 7]
C = [5, 5]


Example Output

Output 1:

 5
Output 2:

14


Example Explanation

Explanation 1:

Only valid possibility is to take the given item.
Explanation 2:

Take the second item twice.
 */
public class UnboundedKnapsack {
    public static void main(String[] args) {
        UnboundedKnapsack knapsack = new UnboundedKnapsack();
        /*ArrayList<Integer> value = new ArrayList<>(Arrays.asList(5));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(10));
        int capacity = 10;*/
        ArrayList<Integer> value = new ArrayList<>(Arrays.asList(6,7));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(5,5));
        int capacity = 10;
        System.out.println("Return the maximum value that fills the knapsack completely\n" +
                "\n");
        System.out.println(knapsack.findMaxValue(capacity,value,weight));

    }

    private int findMaxValue(int capacity, ArrayList<Integer> value, ArrayList<Integer> weight) {
        int[] dp = new int[capacity+1];
        for(int i = 0;i<=capacity;i++){
            for(int j=0;j<value.size();j++){
                if(weight.get(j)<=i){
                    dp[i] = Integer.max(dp[i],value.get(j)+dp[i-weight.get(j)]);
                }
            }
        }
        return dp[capacity];
    }
}
