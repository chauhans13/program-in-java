package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_19_Advance_DSA_Trees_1_Structure_Traversal;

import java.util.ArrayList;
import java.util.Stack;

/*
Q1. Inorder Traversal
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree, return the inorder traversal of its nodes' values.



Problem Constraints

1 <= number of nodes <= 105



Input Format

First and only argument is root node of the binary tree, A.



Output Format

Return an integer array denoting the inorder traversal of the given binary tree.



Example Input

Input 1:

   1
    \
     2
    /
   3
Input 2:

   1
  / \
 6   2
    /
   3


Example Output

Output 1:

 [1, 3, 2]
Output 2:

 [6, 1, 3, 2]


Example Explanation

Explanation 1:

 The Inorder Traversal of the given tree is [1, 3, 2].
Explanation 2:

 The Inorder Traversal of the given tree is [6, 1, 3, 2].




Expected Output
Provide sample input and click run to see the correct output for the provided input. Use this to improve your problem understanding and test edge cases
Arg 1: A Binary Tree, -1 signifies a NULL child, For e.g 6 9 4 -1 -1 8 -1 -1 3 -1 -1
tree-icon
 */
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x){
        this.val = x;
        this.left = null;
        this.right = null;
    }
}
public class TreeInorderTraversal {
    public static void main(String[] args) {
        TreeInorderTraversal inorderTraversal = new TreeInorderTraversal();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(6);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);
       System.out.println("Travesal Inorder Tree Using Recursion="+inorderTraversal.inorderTraversal(root));
        ArrayList<Integer> result = new ArrayList<>();
        inorderTraversal.inorderTravsalUsingIteration(root,result);
        System.out.println("Travesal Inorder Tree Using Iteration="+result);
    }
    public ArrayList<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        inorderTravsalUsingRecursion(root, result);
        return result;
    }

    private void inorderTravsalUsingRecursion(TreeNode root, ArrayList<Integer> result) {
        if(root == null) return;
        inorderTravsalUsingRecursion(root.left, result);
        result.add(root.val);
        inorderTravsalUsingRecursion(root.right,result);
    }

    private ArrayList<Integer> inorderTravsalUsingIteration(TreeNode root, ArrayList<Integer> result) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        while (current !=null || !stack.empty()){
            if(current!=null){
                stack.push(current);
                current = current.left;
            }else {
                current = stack.pop();
                result.add(current.val);
                current = current.right;
            }
        }
       return result;

    }

}
