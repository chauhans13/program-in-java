package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_20_Advance_DSA_Trees_2_Views_Types;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/*
Q1. Level Order
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree, return the level order traversal of its nodes' values. (i.e., from left to right, level by level).



Problem Constraints

1 <= number of nodes <= 105



Input Format

First and only argument is root node of the binary tree, A.



Output Format

Return a 2D integer array denoting the level order traversal of the given binary tree.



Example Input

Input 1:

    3
   / \
  9  20
    /  \
   15   7
Input 2:

   1
  / \
 6   2
    /
   3


Example Output

Output 1:

 [
   [3],
   [9, 20],
   [15, 7]
 ]
Output 2:

 [
   [1]
   [6, 2]
   [3]
 ]


Example Explanation

Explanation 1:

 Return the 2D array. Each row denotes the traversal of each level.

 */
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        this.val = val;
        left = right =null;
    }
}
public class LevelOrder {
    public static void main(String[] args) {
        LevelOrder levelOrder = new LevelOrder();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(" return the level order traversal of its nodes' values. (i.e., from left to right, level by level)="+
                levelOrder.getLevelOrderTreeValues(root));
    }

    private ArrayList<ArrayList<Integer>> getLevelOrderTreeValues(TreeNode root) {
        ArrayList<ArrayList<Integer>> levelOrderItems = new ArrayList<>();
        if (root == null) {
            return levelOrderItems;  // Return an empty list if root is null
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()){
            int qs = queue.size();
            ArrayList<Integer> item = new ArrayList<>();
            for(int i =0;i<qs;i++){
                TreeNode rn = queue.remove();
                item.add(rn.val);
                if(rn.left!=null)
                    queue.add(rn.left);
                if(rn.right!=null)
                    queue.add(rn.right);
            }
            levelOrderItems.add(item);

        }
        return levelOrderItems;
    }
}
