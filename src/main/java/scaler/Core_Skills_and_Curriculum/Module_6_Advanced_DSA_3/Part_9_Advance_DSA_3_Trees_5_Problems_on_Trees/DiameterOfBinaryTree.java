package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_9_Advance_DSA_3_Trees_5_Problems_on_Trees;
/*
Q4. Diameter of binary tree
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a Binary Tree A consisting of N integer nodes, you need to find the diameter of the tree.

The diameter of a tree is the number of edges on the longest path between two nodes in the tree.



Problem Constraints

0 <= N <= 105



Input Format

First and only Argument represents the root of binary tree A.



Output Format

Return an single integer denoting the diameter of the tree.



Example Input

Input 1:

           1
         /   \
        2     3
       / \
      4   5
Input 2:

            1
          /   \
         2     3
        / \     \
       4   5     6


Example Output

Output 1:

 3
Output 2:

 4


Example Explanation

Explanation 1:

 Longest Path in the tree is 4 -> 2 -> 1 -> 3 and the number of edges in this path is 3 so diameter is 3.
Explanation 2:

 Longest Path in the tree is 4 -> 2 -> 1 -> 3 -> 6 and the number of edges in this path is 4 so diameter is 4.
 */
class TreeNode {
     int val;
      TreeNode left;
      TreeNode right;
      TreeNode(int x) {
       val = x;
       left=null;
       right=null;
      }
  }
public class DiameterOfBinaryTree {
    int ans = -1;
    public static void main(String[] args) {

        DiameterOfBinaryTree diameterOfBinaryTree = new DiameterOfBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println("Return an single integer denoting the diameter of the tree.\n ");
        diameterOfBinaryTree.findDiameterOfTree(root);


    }

    private int findDiameterOfTree(TreeNode root) {
        if(root==null) return -1;
        int lh = findDiameterOfTree(root.left);
        int rh = findDiameterOfTree(root.right);
        ans = Math.max(ans, (lh +rh +2));
        return Math.max(lh , rh) +1;
    }


}
