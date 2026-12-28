package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_20_Advance_DSA_Trees_2_Views_Types;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/*
Q2. Binary Tree From Inorder And Postorder
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given the inorder and postorder traversal of a tree, construct the binary tree.



NOTE: You may assume that duplicates do not exist in the tree.





Problem Constraints

1 <= number of nodes <= 105



Input Format

First argument is an integer array A denoting the inorder traversal of the tree.

Second argument is an integer array B denoting the postorder traversal of the tree.



Output Format

Return the root node of the binary tree.



Example Input

Input 1:

 A = [2, 1, 3]
 B = [2, 3, 1]
Input 2:

 A = [6, 1, 3, 2]
 B = [6, 3, 2, 1]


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
public class BinaryTreeFromInorderAndPostorder {
    public static void main(String[] args) {
        BinaryTreeFromInorderAndPostorder inorderAndPostorder = new BinaryTreeFromInorderAndPostorder();
        ArrayList<Integer> inorder = new ArrayList<>(Arrays.asList(6, 1, 3, 2));
        ArrayList<Integer> postorder = new ArrayList<>(Arrays.asList(6, 3, 2, 1));
        TreeNode root1 = inorderAndPostorder.buildTreeUsingRecursion(inorder, postorder);
        System.out.println("Binary tree constructed using recursion:");
        inorderAndPostorder.printTree(root1);

        TreeNode root2 = inorderAndPostorder.buildTreeUsingHashMap(inorder, postorder);
        System.out.println("\nBinary tree constructed using HashMap:");
        inorderAndPostorder.printTree(root2);
    }

    private TreeNode buildTreeUsingRecursion(ArrayList<Integer> inorder, ArrayList<Integer> postorder) {
        return constructTree(inorder, postorder, 0, inorder.size() - 1, 0, postorder.size() - 1);

    }

    //ArrayList<Integer> inorder = new ArrayList<>(Arrays.asList(6, 1, 3, 2));
    //ArrayList<Integer> postorder = new ArrayList<>(Arrays.asList(6, 3, 2, 1));
    private TreeNode constructTree(ArrayList<Integer> inorder, ArrayList<Integer> postorder, int isi, int iei, int psi, int pei) {
        if (isi > iei || psi > pei) {
            return null;
        }
        TreeNode root = new TreeNode(postorder.get(pei));
        int idx = inorder.indexOf(postorder.get(pei));
        int leftTreeSize = idx - isi;
        root.left = constructTree(inorder, postorder, isi, idx - 1, psi, psi + leftTreeSize - 1);
        root.right = constructTree(inorder, postorder, idx + 1, iei, psi + leftTreeSize, pei - 1);

        return root;
    }

    private TreeNode buildTreeUsingHashMap(ArrayList<Integer> inorder, ArrayList<Integer> postorder) {
        HashMap<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.size(); i++) {
            inorderMap.put(inorder.get(i), i);
        }
        return constructTreeUsingHashMap(inorderMap, postorder, 0, inorder.size() - 1, 0, postorder.size() - 1);
    }

    private TreeNode constructTreeUsingHashMap(HashMap<Integer, Integer> inorderMap, ArrayList<Integer> postorder,int isi, int iei, int psi, int pei) {
        if (isi > iei || psi > pei) {
            return null;
        }
         TreeNode root = new TreeNode(postorder.get(pei));
        int idx = inorderMap.get(postorder.get(pei));
        int leftTreeSize = idx - isi;
        root.left = constructTreeUsingHashMap(inorderMap, postorder, isi, idx - 1, psi, psi + leftTreeSize - 1);
        root.right = constructTreeUsingHashMap(inorderMap, postorder, idx + 1, iei, psi + leftTreeSize, pei - 1);
        return root;
    }

    private void printTree(TreeNode root) {
        if (root == null) return;
        printTree(root.left);
        System.out.print(root.val + " ");
        printTree(root.right);
    }
}
