package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_14_Advance_DSA_LinkedListBasicProblems;
/*
Q3. Insert in Linked List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given A which is the head of a linked list. Also given is the value B and position C. Complete the function that should insert a new node with the said value at the given position.

Notes:

In case the position is more than length of linked list, simply insert the new node at the tail only.
In case the pos is 0, simply insert the new node at head only.
Follow 0-based indexing for the node numbering.


Problem Constraints

0 <= size of linked list <= 105

1 <= value of nodes <= 109

1 <= B <= 109

0 <= C <= 105



Input Format

The first argument A is the head of a linked list.

The second argument B is an integer which denotes the value of the new node

The third argument C is an integer which denotes the position of the new node



Output Format

Return the head of the linked list


Example Input

Input 1:
A = 1 -> 2
B = 3
C = 0
Input 2:
A = 1 -> 2
B = 3
C = 1


Example Output

Output 1:
3 -> 1 -> 2
Output 2:
1 -> 3 -> 2


Example Explanation

For Input 1:
The new node is add to the head of the linked list
For Input 2:
The new node is added after the first node of the linked list
 */
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class InsertLinkedList {
    public static void main(String[] args) {
        InsertLinkedList insert = new InsertLinkedList();
       /* ListNodes head = new ListNodes(1);
        head.next = new ListNodes(2);
        int val = 3;
        int pos = 1;*/
        ListNode head = new ListNode(7);
        int val = 5;
        int pos = 7;

        head = insert.addValueInSpecifiedPosition(head, val, pos);

        // Printing the linked list
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    private ListNode addValueInSpecifiedPosition(ListNode head, int val, int pos) {
        ListNode newNode = new ListNode(val);
        if (pos == 0 || head==null) {
            newNode.next = head;
            return newNode;
        }

        ListNode temp = head;
        for (int i = 1; i < pos && temp.next != null; i++) {
            temp = temp.next;
        }

       /* if (temp != null) {*/
            newNode.next = temp.next;
            temp.next = newNode;
       // }
        return head;
    }
}
