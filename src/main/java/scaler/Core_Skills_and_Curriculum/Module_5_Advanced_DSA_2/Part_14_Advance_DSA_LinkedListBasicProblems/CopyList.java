package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_14_Advance_DSA_LinkedListBasicProblems;
/*
Q2. Copy List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given a linked list A
Each node in the linked list contains two pointers: a next pointer and a random pointer
The next pointer points to the next node in the list
The random pointer can point to any node in the list, or it can be NULL
Your task is to create a deep copy of the linked list A
The copied list should be a completely separate linked list from the original list, but with the same node values and random pointer connections as the original list
You should create a new linked list B, where each node in B has the same value as the corresponding node in A
The next and random pointers of each node in B should point to the corresponding nodes in B (rather than A)


Problem Constraints

0 <= |A| <= 106



Input Format

The first argument of input contains a pointer to the head of linked list A.



Output Format

Return a pointer to the head of the required linked list.



Example Input

Given list
   1 -> 2 -> 3
with random pointers going from
  1 -> 3
  2 -> 1
  3 -> 1



Example Output

   1 -> 2 -> 3
with random pointers going from
  1 -> 3
  2 -> 1
  3 -> 1



Example Explanation

You should return a deep copy of the list. The returned answer should not contain the same node as the original list, but a copy of them. The pointers in the returned list should not link to any node in the original input list.
 */

class RandomListNode{
    int val;
    RandomListNode next;
    RandomListNode random;
    RandomListNode(int val){
        this.val = val;
        this.next = null;
        this.random = null;
    }

}
public class CopyList {
    public static void main(String[] args) {
        CopyList copyList = new CopyList();
        RandomListNode head = new RandomListNode(1);
        head.next = new RandomListNode(2);
        head.next.next =  new RandomListNode(3);
        // Setting up random pointers
        head.random = head.next.next; // 1 -> 3
        head.next.random = head;      // 2 -> 1
        head.next.next.random = head; // 3 -> 1
        //RandomListNode randomList =copyList.copyRandomList(head);
        RandomListNode randomList =copyList.copyRandomList_1(head);

        // Print copied list to verify
        RandomListNode temp = randomList;
        while (temp != null) {
            System.out.print("Node: " + temp.val);
            if (temp.random != null) {
                System.out.print(", Random: " + temp.random.val);
            } else {
                System.out.print(", Random: null");
            }
            System.out.println();
            temp = temp.next;
        }

    }

    private RandomListNode copyRandomList(RandomListNode head) {

        if(head == null)
            return head;

        RandomListNode t1 = head;
       while(t1.next !=null){
           RandomListNode cn = new RandomListNode(t1.val);
           cn.next = t1.next;
           t1.next = cn;
           t1 = t1.next.next;
       }
        RandomListNode chead = head.next;
        t1 = head;
        while(t1!=null){
            if(t1.random!=null)
                t1.next.random = t1.random.next;
            t1 = t1.next.next;
        }
        t1 = head;
        RandomListNode t2=chead;
        while (t2.next!=null){
            t1.next = t1.next.next;
            t2.next = t2.next.next;

            t1 = t1.next;
            t2 = t2.next;
        }
        t1.next = null;
        return chead;
    }

    public RandomListNode copyRandomList_1(RandomListNode head) {
        if (head == null) {
            return null;
        }

        // Step 1: Create new nodes and insert them after each original node
        RandomListNode curr = head;
        while (curr != null) {
            RandomListNode copy = new RandomListNode(curr.val);
            copy.next = curr.next;
            curr.next = copy;
            curr = copy.next;
        }

        // Step 2: Assign the random pointers for the copied nodes
        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }

        // Step 3: Separate the original and copied lists
        curr = head;
        RandomListNode copiedHead = head.next;
        RandomListNode copy = copiedHead;
        while (curr != null) {
            curr.next = curr.next.next; // Restore original list
            if (copy.next != null) {
                copy.next = copy.next.next; // Restore copied list
            }
            curr = curr.next;
            copy = copy.next;
        }

        return copiedHead;
    }

}
