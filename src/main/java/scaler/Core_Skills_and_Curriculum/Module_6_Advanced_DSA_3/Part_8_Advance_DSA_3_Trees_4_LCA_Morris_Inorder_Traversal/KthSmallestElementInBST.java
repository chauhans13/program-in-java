package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_8_Advance_DSA_3_Trees_4_LCA_Morris_Inorder_Traversal;

import java.util.ArrayList;

/*
Q2. Kth Smallest Element In BST
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary search tree represented by root A, write a function to find the Bth smallest element in the tree.



Problem Constraints

1 <= Number of nodes in binary tree <= 100000

0 <= node values <= 10^9



Input Format

First and only argument is head of the binary tree A.



Output Format

Return an integer, representing the Bth element.



Example Input

Input 1:


            2
          /   \
         1    3
B = 2
Input 2:


            3
           /
          2
         /
        1
B = 1



Example Output

Output 1:

 2
Output 2:

 1


Example Explanation

Explanation 1:

2nd element is 2.
Explanation 2:

1st element is 1.
 */
public class KthSmallestElementInBST {

    public static void main(String[] args) {
        KthSmallestElementInBST smallestElementInBST = new KthSmallestElementInBST();

        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        int B=2;
        System.out.println("Return the LCA of the two nodes\n");
        smallestElementInBST.kthsmallest(root,B);
    }
    int count = 0;
    int ans = -1;
    private int kthsmallest(TreeNode root, int B) {
        TreeNode curr = root;
        while(curr!=null){
            if(curr.left == null){
                B--;
                if(B == 0)
                    return curr.val;
                curr = curr.right;
            }
            else {
                TreeNode temp = curr.left;
                while (temp.right != null && temp.right != curr) {
                    temp = temp.right;
                }
                if (temp.right == null) {
                    temp.right = curr;
                    curr = curr.left;
                } else {
                    temp.right = null;
                    B--;
                    if (B == 0)
                        return curr.val;
                    curr = curr.right;
                }
            }
        }
        return -1;
    }

    private void travesalFindKthIndex(TreeNode root, int B){
        if(root == null)
            return;
        travesalFindKthIndex(root.left,B);
        count++;
        if(B == root.val) ans = root.val;
        travesalFindKthIndex(root.right,B);
    }
}
