package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_7_Advance_DSA_4_Knapsack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/*
Q1. Fractional Knapsack
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given two integer arrays A and B of size N each which represent values and weights associated with N items respectively.

Also given an integer C which represents knapsack capacity.

Find out the maximum total value that we can fit in the knapsack. If the maximum total value is ans, then return ⌊ans × 100⌋ , i.e., floor of (ans × 100).

NOTE:

You can break an item for maximizing the total value of the knapsack



Problem Constraints

1 <= N <= 105

1 <= A[i], B[i] <= 103

1 <= C <= 103




Input Format

First argument is an integer array A of size N denoting the values on N items.

Second argument is an integer array B of size N denoting the weights on N items.

Third argument is an integer C denoting the knapsack capacity.




Output Format

Return a single integer denoting the maximum total value of A such that sum of the weights of this subset is smaller than or equal to C.



Example Input

Input 1:

 A = [60, 100, 120]
 B = [10, 20, 30]
 C = 50
Input 2:

 A = [10, 20, 30, 40]
 B = [12, 13, 15, 19]
 C = 10


Example Output

Output 1:

 24000
Output 2:

 2105


Example Explanation

Explanation 1:

Taking the full items with weight 10 and 20 and 2/3 of the item with weight 30 will give us
the maximum value i.e 60 + 100 + 80 = 240. So we return 24000.
Explanation 2:

Taking 10/19 the fourth item gives us the maximum value i.e. 21.0526. So we return 2105.
 */
class Pair{
    int val;
    int weight;
    double r;
     Pair(int val,int weight) {
        this.val = val;
        this.weight = weight;
        this.r = ((1.0*val)/weight);
    }
}

public class FractionalKnapsack {
    public static void main(String[] args) {
        FractionalKnapsack knapsack = new FractionalKnapsack();
        /*ArrayList<Integer> value = new ArrayList<>(Arrays.asList(60, 100, 120));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(10, 20, 30));
        int capacity = 50;*/
        /*ArrayList<Integer> value = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(12, 13, 15, 19));
        int capacity = 10;*/
        ArrayList<Integer> value = new ArrayList<>(Arrays.asList(3));
        ArrayList<Integer> weight = new ArrayList<>(Arrays.asList(20));
        int capacity = 17;
        System.out.println("Return a single integer denoting the maximum total value of A such that sum of the weights of this subset is smaller than or equal to C.");
        System.out.println(knapsack.findMaxiumValue(value,weight,capacity));
    }

    private int findMaxiumValue(ArrayList<Integer> value, ArrayList<Integer> weight, int capacity) {
        ArrayList<Pair> arr = new ArrayList<>();
        for(int i=0;i<value.size();i++){
            arr.add(new Pair(value.get(i),weight.get(i)));
        }
        Collections.sort(arr, new Comparator<Pair>() {
            @Override
            public int compare(Pair a, Pair b) {
                if(a.r<b.r)
                    return 1;
                 if(a.r>b.r)
                     return -1;
                 return 0;
            }
        });
        double ans =0;
        for(int i=0;i<value.size();i++){
            Pair pair = arr.get(i);
            if(pair.weight<=capacity){
                capacity = capacity-pair.weight;
                ans += pair.val;
            }else{
                ans += capacity*pair.r;
                break;
            }

        }
        ans = ans*100;
        return (int) Math.floor(ans+ 0.000001);

    }
}
