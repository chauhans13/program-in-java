package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_9_Advance_DSA_3_Trees_5_Problems_on_Trees;

//import org.omg.PortableInterceptor.INACTIVE;

import java.util.*;

/*
Q2. Vertical Order traversal
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a binary tree, return a 2-D array with vertical order traversal of it. Go through the example and image for more details.


NOTE: If 2 Tree Nodes shares the same vertical level then the one with lesser depth will come first.



Problem Constraints

0 <= number of nodes <= 105



Input Format

First and only arument is a pointer to the root node of binary tree, A.



Output Format

Return a 2D array denoting the vertical order traversal of tree as shown.



Example Input

Input 1:

      6
    /   \
   3     7
  / \     \
 2   5     9
Input 2:

      1
    /   \
   3     7
  /       \
 2         9


Example Output

Output 1:

 [
    [2],
    [3],
    [6, 5],
    [7],
    [9]
 ]
Output 2:

 [
    [2],
    [3],
    [1],
    [7],
    [9]
 ]


Example Explanation

Explanation 1:

 First row represent the verical line 1 and so on.
 */
class Pairs{
        TreeNode node;
        int level;
        Pairs(TreeNode node, int level){
                this.node = node;
                this.level = level;
        }
}
public class VerticalOrderTraversal {
        public static void main(String[] args) {
                VerticalOrderTraversal verticalOrderTraversal = new VerticalOrderTraversal();
                TreeNode root = new TreeNode(1);
                root.left = new TreeNode(2);
                root.right = new TreeNode(3);
                root.left.left = new TreeNode(4);
                root.left.right = new TreeNode(5);
                System.out.println("Return an array, representing the Vertical view of the binary tree..\n ");
                verticalOrderTraversal.verticalOrderTraversal(root);

        }
        public ArrayList<ArrayList<Integer>> verticalOrderTraversal(TreeNode root) {
                ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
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
                        ans.add(map.get(i));
                }
                return ans;
        }
}
