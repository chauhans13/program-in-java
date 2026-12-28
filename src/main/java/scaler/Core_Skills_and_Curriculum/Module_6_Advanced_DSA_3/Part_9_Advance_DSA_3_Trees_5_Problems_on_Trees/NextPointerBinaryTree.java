package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_9_Advance_DSA_3_Trees_5_Problems_on_Trees;
/*
Q1. Next Pointer Binary Tree
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree,

Populate each next pointer to point to its next right node. If there is no next right node, the next pointer should be set to NULL.

Initially, all next pointers are set to NULL.

Assume perfect binary tree.



Problem Constraints

1 <= Number of nodes in binary tree <= 100000

0 <= node values <= 10^9



Input Format

First and only argument is head of the binary tree A.



Output Format

Return the head of the binary tree after the changes are made.



Example Input

Input 1:


     1
    /  \
   2    3
Input 2:


        1
       /  \
      2    5
     / \  / \
    3  4  6  7


Example Output

Output 1:


        1 -> NULL
       /  \
      2 -> 3 -> NULL
Output 2:


         1 -> NULL
       /  \
      2 -> 5 -> NULL
     / \  / \
    3->4->6->7 -> NULL


Example Explanation

Explanation 1:

Next pointers are set as given in the output.
Explanation 2:

Next pointers are set as given in the output.
 */
  class TreeLinkNode {
      int val;
      TreeLinkNode left, right, next;
      TreeLinkNode(int x) { val = x; }
  }
public class NextPointerBinaryTree {
    public static void main(String[] args) {
        NextPointerBinaryTree pointerBinaryTree = new NextPointerBinaryTree();
        TreeLinkNode root = new TreeLinkNode(1);
        root.left = new TreeLinkNode(2);
        root.right = new TreeLinkNode(3);
        System.out.println("Return the head of the binary tree after the changes are made.\n");
        pointerBinaryTree.connect(root);

    }

    private void connect(TreeLinkNode root) {
        TreeLinkNode dummy = new TreeLinkNode(-1);
        TreeLinkNode tmp = dummy;
        TreeLinkNode curr = root;
        while(curr!=null){
            if(curr.left!=null){
                tmp.next = curr.left;
                tmp = tmp.next;
            }
            if(curr.right!=null){
                tmp.next = curr.right;
                tmp = tmp.next;
            }
            curr = curr.next;
            if(curr == null){
                curr = dummy.next;
                dummy.next = null;
                tmp = dummy;
            }
        }

    }
}
