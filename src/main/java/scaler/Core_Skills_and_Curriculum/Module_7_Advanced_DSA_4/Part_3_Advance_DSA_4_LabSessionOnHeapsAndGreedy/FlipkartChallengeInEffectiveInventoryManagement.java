package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_3_Advance_DSA_4_LabSessionOnHeapsAndGreedy;

import java.util.*;

/*
Q4. Flipkart's Challenge in Effective Inventory Management
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

In the recent expansion into grocery delivery, Flipkart faces a crucial challenge in effective inventory management. Each grocery item on the platform carries its own expiration date and profit margin, represented by two arrays, A and B of size N. A[i] denotes the time left before expiration date for the ith item, and B[i] denotes profit margin for the ith item. To mitigate potential losses due to expiring items, Flipkart is seeking a strategic solution.

The objective is to identify a method to strategically buy certain items, ensuring they are sold before their expiration date, thereby maximizing overall profit. Can you assist Flipkart in developing an innovative approach to optimize their grocery inventory and enhance profitability?

Your task is to find the maximum profit one can earn by buying groceries considering that you can only buy one grocery item at a time.

NOTE:

You can assume that it takes 1 minute to buy a grocery item, so you can only buy the ith grocery item when the current time <= A[i] - 1.
You can start buying from day = 0.
Return your answer modulo 109 + 7.







Problem Constraints

1 <= N <= 105
1 <= A[i] <= 109
0 <= B[i] <= 109



Input Format

The first argument is an integer array A represents the deadline for buying the grocery items.
The second argument is an integer array B represents the profit obtained after buying the grocery items.



Output Format

Return an integer denoting the maximum profit you can earn.



Example Input

Input 1:

 A = [1, 3, 2, 3, 3]
 B = [5, 6, 1, 3, 9]
Input 2:

 A = [3, 8, 7, 5]
 B = [3, 1, 7, 19]


Example Output

Output 1:

 20
Output 2:

 30


Example Explanation

Explanation 1:





 At time 0, buy item with profit 5.
 At time 1, buy item with profit 6.
 At time 2, buy item with profit 9.
 At time = 3 or after , you can't buy any item, as there is no item with deadline >= 4.
 So, total profit that one can earn is 20.
Explanation 2:

 At time 0, buy item with profit 3.
 At time 1, buy item with profit 1.
 At time 2, buy item with profit 7.
 At time 3, buy item with profit 19.
 We are able to buy all items within their deadline. So, total profit that one can earn is 30.
 */
public class FlipkartChallengeInEffectiveInventoryManagement {
    public static void main(String[] args) {
        FlipkartChallengeInEffectiveInventoryManagement management = new FlipkartChallengeInEffectiveInventoryManagement();
        ArrayList<Integer> exp = new ArrayList<>(Arrays.asList(1, 3, 2, 3, 3));
        ArrayList<Integer> profit = new ArrayList<>(Arrays.asList(5, 6, 1, 3, 9));
        System.out.println("Return an integer denoting the maximum profit you can earn.");
        System.out.println(management.getMaxProfit(exp,profit));
    }

    private int getMaxProfit(ArrayList<Integer> exp, ArrayList<Integer> profit) {
        int ans =0;
        int time =0;
        ArrayList<Pair> input = new ArrayList<>();
        for(int i=0;i<exp.size();i++){
            input.add(new Pair(exp.get(i),profit.get(i)));
        }
        Collections.sort(input,(a,b)->{
                return a.exp - b.exp;
        });
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        //pq.add(input.get(0).profit);
        for(int i=0;i<input.size();i++){
            Pair pair = input.get(i);
            if(time<pair.exp){
                pq.add(pair.profit);
                time++;
            }else{
                if(!pq.isEmpty() && pq.peek() < pair.profit){
                    pq.poll();
                    pq.add(pair.profit);
                }
            }
        }
        while(!pq.isEmpty()){
            ans = (ans + pq.remove())%1000000007;
        }
        return ans;
    }
}
class Pair{
    int exp;
    int profit;
    Pair(int e, int p){
        this.exp = e;
        this.profit = p;
    }
}
