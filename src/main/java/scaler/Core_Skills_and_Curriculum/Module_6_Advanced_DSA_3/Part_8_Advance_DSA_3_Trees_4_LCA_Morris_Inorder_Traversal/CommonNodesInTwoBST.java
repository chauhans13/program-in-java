package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_8_Advance_DSA_3_Trees_4_LCA_Morris_Inorder_Traversal;

import java.util.HashSet;

/*
Q2. Common Nodes in Two BST
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given two BST's A and B, return the (sum of all common nodes in both A and B) % (109 +7) .

In case there is no common node, return 0.

NOTE:

Try to do it one pass through the trees.



Problem Constraints

1 <= Number of nodes in the tree A and B <= 105

1 <= Node values <= 106



Input Format

First argument represents the root of BST A.

Second argument represents the root of BST B.



Output Format

Return an integer denoting the (sum of all common nodes in both BST's A and B) % (109 +7) .



Example Input

Input 1:

 Tree A:
    5
   / \
  2   8
   \   \
    3   15
        /
        9

 Tree B:
    7
   / \
  1  10
   \   \
    2  15
       /
      11
Input 2:

  Tree A:
    7
   / \
  1   10
   \   \
    2   15
        /
       11

 Tree B:
    7
   / \
  1  10
   \   \
    2  15
       /
      11


Example Output

Output 1:

 17
Output 2:

 46


Example Explanation

Explanation 1:

 Common Nodes are : 2, 15
 So answer is 2 + 15 = 17
Explanation 2:

 Common Nodes are : 7, 2, 1, 10, 15, 11
 So answer is 7 + 2 + 1 + 10 + 15 + 11 = 46
 */
public class CommonNodesInTwoBST {
    public static void main(String[] args) {
        CommonNodesInTwoBST nodesInTwoBST = new CommonNodesInTwoBST();
        TreeNode root1 = new TreeNode(5);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(8);
        root1.left.left = new TreeNode(3);
        root1.right.right = new TreeNode(15);
        root1.right.right.left = new TreeNode(9);

        TreeNode root2 = new TreeNode(7);
        root2.left = new TreeNode(1);
        root2.right = new TreeNode(10);
        root2.left.right = new TreeNode(2);
        root2.right.right = new TreeNode(15);
        root2.right.right.left = new TreeNode(11);
        System.out.println("Return an integer denoting the (sum of all common nodes in both BST's A and B) % (109 +7)=\n");
        System.out.println(nodesInTwoBST.sumOfCommandNodes(root1,root2));
    }

    HashSet<Integer> values = new HashSet<>();
    int ans = 0;
    private int sumOfCommandNodes(TreeNode root1, TreeNode root2) {
        travsalTree1(root1);
        trasavalTree2(root2);
        return ans;
    }

    private void trasavalTree2(TreeNode root) {
        if(root == null) return;
        trasavalTree2(root.left);
        if(values.contains(root.val)){
            ans += root.val;
            ans = ans %1000000007;
        }
        trasavalTree2(root.right);
    }

    private void travsalTree1(TreeNode root) {
        if(root == null) return;
        travsalTree1(root.left);
        values.add(root.val);
        travsalTree1(root.right);
    }
}
