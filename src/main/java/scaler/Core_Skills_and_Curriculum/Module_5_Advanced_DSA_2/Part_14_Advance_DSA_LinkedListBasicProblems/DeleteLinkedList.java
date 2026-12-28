package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_14_Advance_DSA_LinkedListBasicProblems;
/*
Q4. Delete in Linked List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given the head of a linked list A and an integer B. Delete the B-th node from the linked list.

Note : Follow 0-based indexing for the node numbering.



Problem Constraints

1 <= size of linked list <= 105
1 <= value of nodes <= 109
0 <= B < size of linked list




Input Format

The first argument A is the head of a linked list.

The second arguement B is an integer.



Output Format

Return the head of the linked list after deletion



Example Input

Input 1:
A = 1 -> 2 -> 3
B = 1
Input 2:
A = 4 -> 3 -> 2 -> 1
B = 0


Example Output

Output 1:
1 -> 3
Output 2:
3 -> 2 -> 1


Example Explanation

For Input 1:
The linked list after deletion is 1 -> 3.
For Input 2:
The linked list after deletion is 3 -> 2 -> 1.
 */

public class DeleteLinkedList {
    public static void main(String[] args) {
        DeleteLinkedList delete = new DeleteLinkedList();
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        int delVal = 1;
        head = delete.deleteNode(head,delVal);
        ListNode temp = head;
        while(temp.next!=null){
            System.out.println(temp.val + "->");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    private ListNode deleteNode(ListNode head, int deleteValue) {
        if(head ==null)
            return head;
        if(head.val == deleteValue){
            head = head.next;
            return head;
        }
        ListNode temp = head;
        while(temp.next!=null){
            if(temp.val == deleteValue){
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;

        }
        return head;
    }
    private ListNode deleteNodeBaseOnIndex(ListNode head, int idx) {
        if(head ==null)
            return head;
        if(idx == 0){
            head = head.next;
            return head;
        }
        ListNode temp = head;
        for(int i=1;i<idx && temp.next!=null;i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;

        return head;
    }
}
