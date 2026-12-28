package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_20_Advance_DSA_Trees_2_Views_Types;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/*
Q4. Right View of Binary tree
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree of integers denoted by root A. Return an array of integers representing the right view of the Binary tree.

Right view of a Binary Tree is a set of nodes visible when the tree is visited from Right side.



Problem Constraints

1 <= Number of nodes in binary tree <= 100000

0 <= node values <= 10^9



Input Format

First and only argument is head of the binary tree A.



Output Format

Return an array, representing the right view of the binary tree.



Example Input

Input 1:


            1
          /   \
         2    3
        / \  / \
       4   5 6  7
      /
     8
Input 2:


            1
           /  \
          2    3
           \
            4
             \
              5


Example Output

Output 1:

 [1, 3, 7, 8]
Output 2:

 [1, 3, 4, 5]


Example Explanation

Explanation 1:

Right view is described.
Explanation 2:

Right view is described.
 */
public class RightViewOfBinaryTree {
    public static void main(String[] args) {
        RightViewOfBinaryTree rightViewOfBinaryTree = new RightViewOfBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.left.right.right = new TreeNode(5);
        System.out.println("Right view of a Binary Tree is a set of nodes visible when the tree is visited from Right side="+
                rightViewOfBinaryTree.listRightViewOfBT(root));
    }

    /*
       Idea is: print the last node of every level
     */
    private ArrayList<Integer> listRightViewOfBT(TreeNode root) {
        ArrayList<Integer> rightView = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            int qs = queue.size();
            for(int i=0;i<qs;i++){
                TreeNode rm = queue.remove();
                if(i == qs-1)
                    rightView.add(rm.val);
                if(rm.left!=null)
                    queue.add(rm.left);
                if(rm.right!=null)
                    queue.add(rm.right);
            }
        }

        return rightView;
    }

    /*
        Idea is: print the first node of every level
     */
    private ArrayList<Integer> listLeftViewOfBT(TreeNode root) {
        ArrayList<Integer> leftView = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            int qs = queue.size();
            for(int i=0;i<qs;i++){
                TreeNode rm = queue.remove();
                if(i == 0)
                    leftView.add(rm.val);
                if(rm.left!=null)
                    queue.add(rm.left);
                if(rm.right!=null)
                    queue.add(rm.right);
            }
        }

        return leftView;
    }
}
