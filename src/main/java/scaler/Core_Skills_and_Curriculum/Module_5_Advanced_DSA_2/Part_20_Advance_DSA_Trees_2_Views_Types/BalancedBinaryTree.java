package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_20_Advance_DSA_Trees_2_Views_Types;
/*
Q3. Balanced Binary Tree
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a root of binary tree A, determine if it is height-balanced.

A height-balanced binary tree is defined as a binary tree in which the depth of the two subtrees of every node never differ by more than 1.



Problem Constraints

1 <= size of tree <= 100000



Input Format

First and only argument is the root of the tree A.



Output Format

Return 0 / 1 ( 0 for false, 1 for true ) for this problem.



Example Input

Input 1:

    1
   / \
  2   3
Input 2:


       1
      /
     2
    /
   3


Example Output

Output 1:

1
Output 2:

0


Example Explanation

Explanation 1:

It is a complete binary tree.
Explanation 2:

Because for the root node, left subtree has depth 2 and right subtree has depth 0.
Difference = 2 > 1.
 */
public class BalancedBinaryTree {
    public static void main(String[] args) {
        BalancedBinaryTree balancedBinaryTree = new BalancedBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        System.out.println("check balance tree is or not="+balancedBinaryTree.isBalanced(root));
        System.out.println("Optimize Solution check balance tree is or not="+balancedBinaryTree.isBalancedOptimize(root));

    }
    boolean isBalance = true;
    private boolean isBalancedOptimize(TreeNode root) {
        traversal(root);
        return isBalance;
    }


    private void traversal(TreeNode root) {
        if(root == null) return;

        int lh = heightOfTree(root.left);
        int rh = heightOfTree(root.right);
        if(Math.abs(lh - rh)>1)
            isBalance = false;
        traversal(root.left);
        traversal(root.right);
    }

    private int heightOfTree(TreeNode node) {
        if(node == null) return -1;
        int lh = heightOfTree(node.left);
        int rh = heightOfTree(node.right);
        return Math.max(lh,rh)+1;

    }
    private int isBalanced(TreeNode root) {
        checkBalanceTreeInOptimzeWay(root);
        return isBalance==false?0:1;
    }
    private int checkBalanceTreeInOptimzeWay(TreeNode node) {
        if(node == null) return -1;
        int lh = checkBalanceTreeInOptimzeWay(node.left);
        int rh = checkBalanceTreeInOptimzeWay(node.right);
        if(Math.abs(lh-rh) >1){
            isBalance=false;
            return 0;
        }
        return Math.max(lh,rh)+1;

    }
}
