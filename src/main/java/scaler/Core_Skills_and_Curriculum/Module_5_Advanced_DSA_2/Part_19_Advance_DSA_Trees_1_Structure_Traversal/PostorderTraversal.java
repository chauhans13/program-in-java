package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_19_Advance_DSA_Trees_1_Structure_Traversal;

import java.util.ArrayList;
import java.util.Stack;

/*
Q1. Postorder Traversal
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree, return the Postorder traversal of its nodes values.



Problem Constraints

1 <= number of nodes <= 105



Input Format

First and only argument is root node of the binary tree, A.



Output Format

Return an integer array denoting the Postorder traversal of the given binary tree.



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

 [3, 2, 1]
Output 2:

 [6, 3, 2, 1]


Example Explanation

Explanation 1:

 The Preoder Traversal of the given tree is [3, 2, 1].
Explanation 2:

 The Preoder Traversal of the given tree is [6, 3, 2, 1].
 */
public class PostorderTraversal {
    public static void main(String[] args) {
        PostorderTraversal postorderTraversal = new PostorderTraversal();
    /*TreeNode root = new TreeNode(1);
    root.left = new TreeNode(6);
    root.right = new TreeNode(2);
    root.right.left = new TreeNode(3);*/
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(9);
        root.right = new TreeNode(4);
        root.right.left = new TreeNode(8);
        root.right.left.right = new TreeNode(3);
       System.out.println("Travesal Postorder Tree Using Recursion="+postorderTraversal.postOrderTraversal(root));
        ArrayList<Integer> result = new ArrayList<>();
        postorderTraversal.postOrderTraversalUsingIteration(root,result);
        System.out.println("Travesal Postorder Tree Using Iteration="+result);
}
    public ArrayList<Integer> postOrderTraversal(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        postOrderTravsalUsingRecursion(root, result);
        return result;
    }

    private void  postOrderTravsalUsingRecursion(TreeNode root, ArrayList<Integer> result) {
        if(root == null) return;
        postOrderTravsalUsingRecursion(root.right,result);
        postOrderTravsalUsingRecursion(root.left, result);
        result.add(root.val);

    }

    private ArrayList<Integer> postOrderTraversalUsingIteration(TreeNode root, ArrayList<Integer> result) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        TreeNode lastVisited = null;
        while (current !=null || !stack.empty()){
            if(current!=null){
                stack.push(current);
                current = current.left;
            }else {
                TreeNode peekNode = stack.peek();
                if (peekNode.right != null && lastVisited != peekNode.right) {
                    current = peekNode.right;
                } else {
                    result.add(peekNode.val);
                    lastVisited = stack.pop();
                }
            }
        }
        return result;

    }
}
