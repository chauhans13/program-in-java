package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_19_Advance_DSA_Trees_1_Structure_Traversal;

import java.util.HashMap;
import java.util.Map;

/*
Q3. Equal Tree Partition
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree A. Check whether it is possible to partition the tree to two trees which have equal sum of values after removing exactly one edge on the original tree.



Problem Constraints

1 <= size of tree <= 100000




0 <= value of node <= 109



Input Format

First and only argument is head of tree A.



Output Format

Return 1 if the tree can be partitioned into two trees of equal sum else return 0.



Example Input

Input 1:


                5
               /  \
              3    7
             / \  / \
            4  6  5  6
Input 2:


                1
               / \
              2   10
                  / \
                 20  2


Example Output

Output 1:

 1
Output 2:

 0


Example Explanation

Explanation 1:

 Remove edge between 5(root node) and 7:
        Tree 1 =                                               Tree 2 =
                        5                                                     7
                       /                                                     / \
                      3                                                     5   6
                     / \
                    4   6
        Sum of Tree 1 = Sum of Tree 2 = 18
Explanation 2:

 The given Tree cannot be partitioned.
 */
public class EqualTreePartition {

    public static void main(String[] args) {
        EqualTreePartition equalTreePartition = new EqualTreePartition();
        /*TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(6);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(6);*/

        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(9);
        root.right = new TreeNode(4);
        root.right.left = new TreeNode(8);
        root.right.left.right = new TreeNode(3);
        System.out.println("Find the Equal Tree Partition=" + equalTreePartition.findEqualTreePartition(root));
    }

    private boolean canPartition = false;

    private int findEqualTreePartition(TreeNode root) {
        int totalSum = sumOfTree(root);
        if (totalSum % 2 != 0) {
            return 0;
        }
        InhanceSumOfTree(root, totalSum / 2);
        return canPartition ? 1 : 0;
    }

    private int sumOfTree(TreeNode root) {
        if (root == null) return 0;
        return root.val + sumOfTree(root.left) + sumOfTree(root.right);
    }

    private int InhanceSumOfTree(TreeNode root, int target) {
        if (root == null) return 0;
        int lSum = InhanceSumOfTree(root.left, target);
        int rSum = InhanceSumOfTree(root.right, target);
        int totalSum = lSum + rSum + root.val;
        if (totalSum == target) {
            canPartition = true;
        }
        return totalSum;
    }


    public int solveUsingHashMap(TreeNode a) {
        Map<Long, Integer > map = new HashMap<>();
        long tot = populate(a, map);
        if (tot == 0)
            return map.getOrDefault(tot, 0) > 1 ? 1 : 0;
        return tot % 2 == 0 && map.containsKey(tot / 2) ? 1 : 0;
    }
    public long populate(TreeNode a, Map < Long, Integer > map) {
        if (a == null)
            return 0;
        long sum = a.val + populate(a.left, map) + populate(a.right, map);
        map.put(sum, map.getOrDefault(sum, 0) + 1);
        return sum;
    }

    public int solve(TreeNode A) {
        if (A == null) {
            return 0;
        }
        long target = sumOfTree(A);
        if (target % 2 == 1) {
            return 0;
        }
        ReturnObj ans = ifSubTreeWithSum(A, target);
        if (ans.res == true) {
            return 1;
        } else {
            return 0;
        }

    }

    public ReturnObj ifSubTreeWithSum(TreeNode A, long target) {
        if (A == null) {
            return new ReturnObj(false, 0);
        }
        ReturnObj leftObj = ifSubTreeWithSum(A.left, target);
        ReturnObj rightObj = ifSubTreeWithSum(A.right, target);

        long totalSum = leftObj.sum + rightObj.sum + A.val;

        if (leftObj.res == true || rightObj.res == true || totalSum == target / 2) {
            return new ReturnObj(true, totalSum);
        } else {
            return new ReturnObj(false, totalSum);
        }
    }

    class ReturnObj {
        boolean res;
        long sum;

        ReturnObj(boolean res, long sum) {
            this.res = res;
            this.sum = sum;
        }
    }
}