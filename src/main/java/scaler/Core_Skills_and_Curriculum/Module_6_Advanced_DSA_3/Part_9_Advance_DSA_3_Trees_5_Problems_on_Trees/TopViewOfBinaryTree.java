package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_9_Advance_DSA_3_Trees_5_Problems_on_Trees;

import java.util.*;

/*
Q3. Top View of Binary tree
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree of integers denoted by root A. Return an array of integers representing the top view of the Binary tree.





The top view of a Binary Tree is a set of nodes visible when the tree is visited from the top.

Return the nodes in any order.




Problem Constraints

1 <= Number of nodes in binary tree <= 100000

0 <= node values <= 10^9



Input Format

First and only argument is head of the binary tree A.



Output Format

Return an array, representing the top view of the binary tree.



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

 [1, 2, 4, 8, 3, 7]
Output 2:

 [1, 2, 3]


Example Explanation

Explanation 1:

Top view is described.
Explanation 2:

Top view is described.
 */
public class TopViewOfBinaryTree {
    public static void main(String[] args) {
        TopViewOfBinaryTree topViewOfBinaryTree = new TopViewOfBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println("Return an array, representing the top view of the binary tree.\n ");
        topViewOfBinaryTree.topViewOfBinaryTree(root);

    }
    public ArrayList<Integer> topViewOfBinaryTree(TreeNode root) {
        ArrayList<Integer>  ans = new ArrayList<>();
        Queue<Pairs> q = new LinkedList<>();
        TreeNode curr = root;
        Map<Integer,ArrayList<Integer>> map = new HashMap<>();
        q.add(new Pairs(curr,0));
        int minVal =0,maxVal = 0;
        while(q.size()!=0){
            Pairs pairs = q.poll();
            minVal = Math.min(minVal,pairs.level);
            maxVal = Math.max(maxVal,pairs.level);
            if(map.containsKey(pairs.level)){
                map.get(pairs.level).add(pairs.node.val);
            }else{
                ArrayList<Integer> val = new ArrayList<>();
                val.add(pairs.node.val);
                map.put(pairs.level,val);
            }

            if(pairs.node.left!=null) q.add(new Pairs(pairs.node.left,pairs.level-1));
            if(pairs.node.right!=null) q.add(new Pairs(pairs.node.right,pairs.level+1));
        }
        for(int i=minVal;i<=maxVal;i++){
            ans.add(map.get(i).get(0));
        }
        return ans;
    }
}
