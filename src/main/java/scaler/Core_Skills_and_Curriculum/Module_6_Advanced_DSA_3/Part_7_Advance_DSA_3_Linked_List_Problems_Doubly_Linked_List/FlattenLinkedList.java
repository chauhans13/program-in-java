package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_7_Advance_DSA_3_Linked_List_Problems_Doubly_Linked_List;
/*
Q3. Flatten a linked list
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a linked list where every node represents a linked list and contains two pointers of its type:

Pointer to next node in the main list (right pointer)
Pointer to a linked list where this node is head (down pointer). All linked lists are sorted.
You are asked to flatten the linked list into a single list. Use down pointer to link nodes of the flattened list. The flattened linked list should also be sorted.



Problem Constraints

1 <= Total nodes in the list <= 100000

1 <= Value of node <= 109



Input Format

The only argument given is head pointer of the doubly linked list.



Output Format

Return the head pointer of the Flattened list.



Example Input

Input 1:

   3 -> 4 -> 20 -> 20 ->30
   |    |    |     |    |
   7    11   22    20   31
   |               |    |
   7               28   39
   |               |
   8               39
Input 2:

   2 -> 4
   |    |
   7    11
   |
   7


Example Output

Output 1:

 3 -> 4 -> 7 -> 7 -> 8 -> 11 -> 20 -> 20 -> 20 -> 22 -> 28 -> 30 -> 31 -> 39 -> 39
Output 2:

 2 -> 4 -> 7 -> 7 -> 11


 */
class NodeList {
    int val;
    NodeList right, down;
    public NodeList(int x) {
        val = x;
        right = down = null;
    }
}
public class FlattenLinkedList {
    public static void main(String[] args) {
        FlattenLinkedList flatten = new FlattenLinkedList();
        NodeList head = new NodeList(3);
        head.down = new NodeList(7);
        head.down.down = new NodeList(7);
        head.down.down.down = new NodeList(8);
        head.right = new NodeList(4);
        head.right.down = new NodeList(11);
        head.right.right = new NodeList(20);
        head.right.right.down = new NodeList(22);
        head.right.right.right = new NodeList(20);
        head.right.right.right.down = new NodeList(20);
        head.right.right.right.down.down = new NodeList(28);
        head.right.right.right.down.down.down = new NodeList(39);
        head.right.right.right.right = new NodeList(30);
        head.right.right.right.right.down = new NodeList(31);
        head.right.right.right.right.down.down = new NodeList(39);

        System.out.println("Return the head pointer of the Flattened list.\n");
        System.out.println(flatten.flatten(head));

    }
    public NodeList flatten(NodeList root) {
        NodeList head = root;
        while(head!=null && head.right!=null){
            NodeList tmp = head.right.right;
            head = mergeList(head,head.right);
            head.right = tmp;
            /*NodeList res = mergeList(head,head.right);
            //delete the merged node and add the result
            NodeList tmp = head;
            NodeList tmp1= head.right;
            NodeList tmp2 = head.right.right;
            tmp.right = null;
            tmp1.right = null;
            res.right = tmp2;
            head = res;*/
        }
        return head;
    }

    private NodeList mergeList(NodeList h1, NodeList h2) {
            if(h1 == null) return h2;
            if(h2 == null) return h1;
            NodeList dt = null;
            NodeList dh = null;
            while(h1!=null && h2!=null){
                if(h1.val <= h2.val){
                    if(dh == null){
                        dh = h1;
                        dt = h1;
                        h1.right = null;
                        h1=h1.down;
                    }else {
                        dt.down = h1;
                        dt = dt.down;
                        h1.right = null;
                        h1 = h1.down;
                    }
                }else if(dh == null){
                        dh = h2;
                        dt = h2;
                        h2.right = null;
                        h2=h2.down;
                    }else{
                        dt.down = h2;
                        dt = dt.down;
                        h2.right = null;
                        h2 = h2.down;
                }

            }
            if(h1!=null){
                dt.down = h1;
            }if(h2!=null){
                dt.down = h2;
        }
        return dh;
    }
}
