package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_9_Advance_DSA_3_Trees_5_Problems_on_Trees;
/*
Q2. Invert the Binary Tree
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree A, invert the binary tree and return it.

Inverting refers to making the left child the right child and vice versa.



Problem Constraints

1 <= size of tree <= 100000



Input Format

First and only argument is the head of the tree A.



Output Format

Return the head of the inverted tree.



Example Input

Input 1:


     1
   /   \
  2     3
Input 2:


     1
   /   \
  2     3
 / \   / \
4   5 6   7


Example Output

Output 1:


     1
   /   \
  3     2
Output 2:


     1
   /   \
  3     2
 / \   / \
7   6 5   4


Example Explanation

Explanation 1:

Tree has been inverted.
Explanation 2:

Tree has been inverted.
 */
public class InvertTheBinaryTree {
    public static void main(String[] args) {
        InvertTheBinaryTree invertTheBinaryTree = new InvertTheBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        System.out.println("Return the head of the inverted tree.\n");
        invertTheBinaryTree.invertTree(root);
    }
    public TreeNode invertTree(TreeNode root) {
            if(root == null) return root;
            invertTree(root.left);
            invertTree(root.right);
            TreeNode tmp = root.left;
            root.left = root.right;
            root.right = tmp;
        return root;
    }
    public TreeNode invertTree_1(TreeNode A) {
        if (A == null) {
            return null;
        }
        TreeNode LST = invertTree(A.left);
        TreeNode RST = invertTree(A.right);

        A.left = RST;
        A.right = LST;

        return A;
    }
}
