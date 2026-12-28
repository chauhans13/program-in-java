package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_8_Advance_DSA_3_Trees_4_LCA_Morris_Inorder_Traversal;

import java.util.ArrayList;

/*
Q1. Recover Binary Search Tree
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Two elements of a Binary Search Tree (BST), represented by root A are swapped by mistake. Tell us the 2 values, when swapped, will restore the Binary Search Tree (BST).

A solution using O(n) space is pretty straightforward. Could you devise a constant space solution?

Note: The 2 values must be returned in ascending order



Problem Constraints

1 <= size of tree <= 100000



Input Format

First and only argument is the head of the tree,A



Output Format

Return the 2 elements which need to be swapped.



Example Input

Input 1:

         1
        / \
       2   3
Input 2:


         2
        / \
       3   1



Example Output

Output 1:

 [2, 1]
Output 2:

 [3, 1]


Example Explanation

Explanation 1:

Swapping 1 and 2 will change the BST to be
         2
        / \
       1   3
which is a valid BST
Explanation 2:

Swapping 1 and 3 will change the BST to be
         2
        / \
       1   3
which is a valid BST
 */
public class RecoverBinarySearchTree {

    public static void main(String[] args) {
        RecoverBinarySearchTree recoverBinarySearchTree = new RecoverBinarySearchTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        System.out.println("Return the 2 elements which need to be swapped.\n");
        recoverBinarySearchTree.recoverTree(root);
    }
    TreeNode one = null, two = null;
    TreeNode curr = null, prev = null;

    private ArrayList<Integer> recoverTree(TreeNode root) {
        ArrayList<Integer> ans= new ArrayList<>();
        travsalBST(root);
        ans.add(two.val);
        ans.add(one.val);
        return ans;
    }
    private void travsalBST(TreeNode root) {
        if(root == null)
            return;
        travsalBST(root.left);
        prev = curr;
        curr = root;
        if(prev !=null && prev.val> curr.val){
            if(one == null){
                one = prev;
                two = curr;
            }else{
                two = curr;
            }
        }
        travsalBST(root.right);
    }
}
