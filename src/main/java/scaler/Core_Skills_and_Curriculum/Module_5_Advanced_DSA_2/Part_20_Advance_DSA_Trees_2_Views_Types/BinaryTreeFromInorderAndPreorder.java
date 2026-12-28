package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_20_Advance_DSA_Trees_2_Views_Types;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Binary Tree From Inorder And Preorder
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given preorder and inorder traversal of a tree, construct the binary tree.

NOTE: You may assume that duplicates do not exist in the tree.



Problem Constraints

1 <= number of nodes <= 105



Input Format

First argument is an integer array A denoting the preorder traversal of the tree.

Second argument is an integer array B denoting the inorder traversal of the tree.



Output Format

Return the root node of the binary tree.



Example Input

Input 1:

 A = [1, 2, 3]
 B = [2, 1, 3]
Input 2:

 A = [1, 6, 2, 3]
 B = [6, 1, 3, 2]


Example Output

Output 1:

   1
  / \
 2   3
Output 2:

   1
  / \
 6   2
    /
   3


Example Explanation

Explanation 1:

 Create the binary tree and return the root node of the tree.


 */
public class BinaryTreeFromInorderAndPreorder {
    public static void main(String[] args) {
        BinaryTreeFromInorderAndPreorder inorderAndPreorder = new BinaryTreeFromInorderAndPreorder();
        ArrayList<Integer> inOrder = new ArrayList<>(Arrays.asList(6, 1, 3, 2));
        ArrayList<Integer> preOrder = new ArrayList<>(Arrays.asList(1, 6, 2, 3));
        TreeNode root = inorderAndPreorder.buildTree(inOrder, preOrder);
        System.out.println("Return the root node of the binary tree.= ");
        inorderAndPreorder.printTree(root);
    }

    private TreeNode buildTree(ArrayList<Integer> inOrder, ArrayList<Integer> preOrder) {

        return constractTree(inOrder,preOrder,0,inOrder.size()-1,0,preOrder.size()-1);
    }

    private TreeNode constractTree(ArrayList<Integer> inOrder, ArrayList<Integer> preOrder, int isi, int iei, int psi, int pei) {
        if(isi>iei || psi > pei)
            return null;
        TreeNode root = new TreeNode(preOrder.get(psi));
        int idx = inOrder.indexOf(preOrder.get(psi));
        int leftTreeSize = idx - isi;
        root.left =  constractTree(inOrder,preOrder,isi,idx-1,psi+1, psi + leftTreeSize);
        root.right = constractTree(inOrder,preOrder,idx + 1, iei, psi + leftTreeSize + 1, pei);

        return root;
    }

    private void printTree(TreeNode root) {
        if (root == null) return;
        printTree(root.left);
        System.out.print(root.val + " ");
        printTree(root.right);
    }
}
