package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_9_Advance_DSA_3_Trees_5_Problems_on_Trees;
/*
Q1. Identical Binary Trees
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given two binary trees, check if they are equal or not.

Two binary trees are considered equal if they are structurally identical and the nodes have the same value.




Problem Constraints

1 <= number of nodes <= 105



Input Format

The first argument is a root node of the first tree, A.

The second argument is a root node of the second tree, B.




Output Format

Return 0 / 1 ( 0 for false, 1 for true ) for this problem.



Example Input

Input 1:

   1       1
  / \     / \
 2   3   2   3
Input 2:

   1       1
  / \     / \
 2   3   3   3


Example Output

Output 1:

 1
Output 2:

 0


Example Explanation

Explanation 1:

 Both trees are structurally identical and the nodes have the same value.
Explanation 2:

 Values of the left child of the root node of the trees are different.
 */
public class IdenticalBinaryTrees {
    public static void main(String[] args) {
        IdenticalBinaryTrees identicalBinaryTrees = new IdenticalBinaryTrees();
        TreeNode tree1 = new TreeNode(1);
        tree1.left = new TreeNode(2);
        tree1.right = new TreeNode(3);
        TreeNode tree2 = new TreeNode(1);
        tree2.left = new TreeNode(2);
        tree2.right = new TreeNode(3);
        System.out.println("Return 0 / 1 ( 0 for false, 1 for true ) for this problem.\n ");
        identicalBinaryTrees.isSameTree(tree1,tree2);
    }
    public int isSameTree(TreeNode root1, TreeNode root2) {
        if(root1 == null && root2 == null) return 1;
        return root1 != null && root2 != null && root1.val == root2.val && (isSameTree(root1.left, root2.left) == 1) &&
                (isSameTree(root1.right, root2.right) == 1) ? 1 : 0;
    }
}
