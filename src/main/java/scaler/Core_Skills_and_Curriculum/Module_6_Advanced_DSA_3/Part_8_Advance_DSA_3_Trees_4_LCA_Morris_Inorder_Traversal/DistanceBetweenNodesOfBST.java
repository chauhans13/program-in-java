package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_8_Advance_DSA_3_Trees_4_LCA_Morris_Inorder_Traversal;
/*
Q3. Distance between Nodes of BST
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary search tree.
Return the distance between two nodes with given two keys B and C. It may be assumed that both keys exist in BST.

NOTE: Distance between two nodes is number of edges between them.



Problem Constraints

1 <= Number of nodes in binary tree <= 1000000

0 <= node values <= 109



Input Format

First argument is a root node of the binary tree, A.

Second argument is an integer B.

Third argument is an integer C.



Output Format

Return an integer denoting the distance between two nodes with given two keys B and C



Example Input

Input 1:


         5
       /   \
      2     8
     / \   / \
    1   4 6   11
 B = 2
 C = 11
Input 2:


         6
       /   \
      2     9
     / \   / \
    1   4 7   10
 B = 2
 C = 6


Example Output

Output 1:

 3
Output 2:

 1


Example Explanation

Explanation 1:

 Path between 2 and 11 is: 2 -> 5 -> 8 -> 11. Distance will be 3.
Explanation 2:

 Path between 2 and 6 is: 2 -> 6. Distance will be 1
 */
public class DistanceBetweenNodesOfBST {
    public static void main(String[] args) {
        DistanceBetweenNodesOfBST betweenNodesOfBST = new DistanceBetweenNodesOfBST();
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(11);
        int B=2,C=11;
        System.out.println("Return an integer denoting the distance between two nodes with given two keys B and C.\n");
        System.out.println(betweenNodesOfBST.findDistance(root,B,C));
    }
    public int solve(TreeNode A, int B, int C) {
            TreeNode cur=A;
            TreeNode lca=null;
            while(cur!=null){
                if(cur.val<B && cur.val<C)
                    cur=cur.right;
                else if(cur.val>B && cur.val>C)
                    cur=cur.left;
                else {
                    lca=cur;
                    break;
                }

            }
            return (distance(lca,B)+distance(lca,C));

        }
        int distance(TreeNode root, int b){
            int count=0;
            while(root!=null){
                if(root.val==b) break;
                else if(root.val>b) {
                    count++;
                    root=root.left;
                }
                else {
                    count++;
                    root=root.right;
                }
            }
            return count;
        }
    private int findDistance(TreeNode root, int B, int C) {
     /*   if(B>C) {
            int tmp = B;
            B = C;
            C = tmp;
        }*/
        return findLCAForDistance(root,B,C);
    }

    private int findLCAForDistance(TreeNode root, int B, int C) {
        if(root == null)
            return 0;
        if(root.val< B && root.val< C)
            findLCAForDistance(root.right,B,C);
        else if(root.val > B  && root.val > C)
           findLCAForDistance(root.left,B,C);
        return distanceFromRoot(root.left,B) + distanceFromRoot(root.right,B);
}

    private int distanceFromRoot(TreeNode root, int B) {
        if(root == null)
            return 0;
        if(root.val == B)
            return 0;
        else if (root.val<B)
            return 1 + distanceFromRoot(root.left,B);
        else
            return 1 + distanceFromRoot(root.right, B);
        }

}
