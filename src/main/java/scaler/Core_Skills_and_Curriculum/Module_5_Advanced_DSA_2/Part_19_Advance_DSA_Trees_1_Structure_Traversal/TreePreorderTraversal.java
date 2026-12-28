package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_19_Advance_DSA_Trees_1_Structure_Traversal;

import javax.print.DocFlavor;
import java.util.ArrayList;
import java.util.Stack;

/*
Q2. Preorder Traversal
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree, return the preorder traversal of its nodes values.



Problem Constraints

1 <= number of nodes <= 105



Input Format

First and only argument is root node of the binary tree, A.



Output Format

Return an integer array denoting the preorder traversal of the given binary tree.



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

 [1, 2, 3]
Output 2:

 [1, 6, 2, 3]



Example Explanation

Explanation 1:

 The Preoder Traversal of the given tree is [1, 2, 3].
Explanation 2:

 The Preoder Traversal of the given tree is [1, 6, 2, 3].
 */
public class TreePreorderTraversal {
    public static void main(String[] args) {
        TreePreorderTraversal preorderTraversal = new TreePreorderTraversal();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(6);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);

        System.out.println("Tree preorder Travsal using Recursion="+preorderTraversal.preorderTraversal(root));
        ArrayList<Integer> result = new ArrayList<>();
        System.out.println("Tree preorder Travsal using Iteration="+preorderTraversal.preorderTraversalUsingIteration(root,result));
    }

    private ArrayList<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        preorderTraversalUsingRecusion(root,result);
        return result;
    }

    private void preorderTraversalUsingRecusion(TreeNode root, ArrayList<Integer> result) {
        if(root == null) return;
        result.add(root.val);
        preorderTraversalUsingRecusion(root.left,result);
        preorderTraversalUsingRecusion(root.right,result);
    }
    private ArrayList<Integer> preorderTraversalUsingIteration(TreeNode root, ArrayList<Integer> result) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        while (current!=null || !stack.isEmpty()){
            if(current!=null){
                result.add(current.val);
                stack.push(current);
                current = current.left;
            }else {
                current = stack.pop();
                current = current.right;
            }

        }
        return result;
    }

}
