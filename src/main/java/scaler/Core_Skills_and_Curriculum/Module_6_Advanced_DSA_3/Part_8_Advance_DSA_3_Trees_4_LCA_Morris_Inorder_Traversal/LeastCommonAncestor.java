package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_8_Advance_DSA_3_Trees_4_LCA_Morris_Inorder_Traversal;

import java.util.ArrayList;

/*
Q1. Least Common Ancestor
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Find the lowest common ancestor in an unordered binary tree A, given two values, B and C, in the tree.


Lowest common ancestor: the lowest common ancestor (LCA) of two nodes and w in a tree or directed acyclic graph (DAG) is the lowest (i.e., deepest) node that has both v and w as descendants.




Problem Constraints

1 <= size of tree <= 100000

1 <= B, C <= 109



Input Format

First argument is head of tree A.

Second argument is integer B.

Third argument is integer C.



Output Format

Return the LCA.



Example Input

Input 1:


      1
     /  \
    2    3
B = 2
C = 3
Input 2:

      1
     /  \
    2    3
   / \
  4   5
B = 4
C = 5


Example Output

Output 1:

 1
Output 2:

 2


Example Explanation

Explanation 1:

 LCA is 1.
Explanation 2:

 LCA is 2.
 */
public class LeastCommonAncestor {
    public static void main(String[] args) {
        LeastCommonAncestor commonAncestor = new LeastCommonAncestor();

        // Constructing the binary tree
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        int B = 4, C = 5; // Both B and C are present
        System.out.println("LCA of " + B + " and " + C + " is: " + commonAncestor.lca(root, B, C)); // Should print 2

        B = 4;
        C = 10; // C is not present
        System.out.println("LCA of " + B + " and " + C + " is: " + commonAncestor.lca(root, B, C)); // Should print -1

        B = 10;
        C = 20; // Both B and C are not present
        System.out.println("LCA of " + B + " and " + C + " is: " + commonAncestor.lca(root, B, C)); // Should print -1
    }


    private int lca(TreeNode root, int B, int C) {
        if(!doesNodeExist(root,B) || !doesNodeExist(root,C))
            return -1;
        TreeNode lcaNode = findLCA(root, B, C);
        return lcaNode.val;

    }
    private TreeNode findLCA(TreeNode root, int B, int C) {
        if(root == null)
            return null;
        if (root.val == B || root.val == C) {
            return root;
        }

        TreeNode left = findLCA(root.left,B,C);
        TreeNode right = findLCA(root.right,B,C);
        if(left!=null && right!=null)
            return root;
        return left != null ? left : right;
    }

    private boolean doesNodeExist(TreeNode root, int val) {
        if (root == null) return false;
        if (root.val == val) return true;
        return doesNodeExist(root.left, val) || doesNodeExist(root.right, val);
    }
}
