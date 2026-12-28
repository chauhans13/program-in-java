package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_1_Advance_DSA_Arrays_One_Dimensionals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/*
Problem Description
There are A beggars sitting in a row outside a temple. Each beggar initially has an empty pot. When the devotees come to the temple, they donate some amount of coins to these beggars. Each devotee gives a fixed amount of coin(according to their faith and ability) to some K beggars sitting next to each other.

Given the amount P donated by each devotee to the beggars ranging from L to R index, where 1 <= L <= R <= A, find out the final amount of money in each beggar's pot at the end of the day, provided they don't fill their pots by any other means.
For ith devotee B[i][0] = L, B[i][1] = R, B[i][2] = P, given by the 2D array B


Problem Constraints
1 <= A <= 2 * 105
1 <= L <= R <= A
1 <= P <= 103
0 <= len(B) <= 105


Input Format
The first argument is a single integer A.
The second argument is a 2D integer array B.


Output Format
Return an array(0 based indexing) that stores the total number of coins in each beggars pot.


Example Input
Input 1:-
A = 5
B = [[1, 2, 10], [2, 3, 20], [2, 5, 25]]


Example Output
Output 1:-
10 55 45 25 25


Example Explanation
Explanation 1:-
First devotee donated 10 coins to beggars ranging from 1 to 2. Final amount in each beggars pot after first devotee: [10, 10, 0, 0, 0]
Second devotee donated 20 coins to beggars ranging from 2 to 3. Final amount in each beggars pot after second devotee: [10, 30, 20, 0, 0]
Third devotee donated 25 coins to beggars ranging from 2 to 5. Final amount in each beggars pot after third devotee: [10, 55, 45, 25, 25]
 */
public class ContinuousSumQuery {
    public static void main(String[] args) {
        ContinuousSumQuery querySum = new ContinuousSumQuery();
        //output 10, 55, 45, 25, 25
        /*int arraySize =5;
        ArrayList<ArrayList<Integer>> query = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 2, 10)),
                new ArrayList<>(Arrays.asList(2, 3, 20)),
                new ArrayList<>(Arrays.asList(2, 5, 25)))
               );*/
        //output 10 14 17 7 7 11 11 6 2 0
        int arraySize =10;
        ArrayList<ArrayList<Integer>> query = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 3, 10)),
                new ArrayList<>(Arrays.asList(6, 9, 2)),
                new ArrayList<>(Arrays.asList(3, 5, 3)),
                new ArrayList<>(Arrays.asList(2, 8, 4)),
                new ArrayList<>(Arrays.asList(6, 7, 5))
        )
        );

        System.out.println("final amount of money in each beggar's pot at the end of the day="+querySum.findFinalAmountInBaggerPot(arraySize,query));
    }

    private ArrayList<Integer> findFinalAmountInBaggerPot(int arraySize, ArrayList<ArrayList<Integer>> query) {
        int[] arr = new int[arraySize];
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<query.size();i++){
            int startIndex = query.get(i).get(0)-1;
            int endingIndex = query.get(i).get(1);
            int val = query.get(i).get(2);
            arr[startIndex] = arr[startIndex] +val;
            if(endingIndex <arr.length)
                arr[endingIndex] =  arr[endingIndex] - val;

        }
        ans.add(arr[0]);
        for(int i=1;i<arr.length;i++){
            ans.add(ans.get(i-1)+arr[i]);
        }
        return ans;
    }
}

