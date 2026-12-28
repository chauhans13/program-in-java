package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_14_Advance_DSA_LinkedListBasicProblems;
/*
Q1. Remove Duplicates from Sorted List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a sorted linked list, delete all duplicates such that each element appears only once.



Problem Constraints

0 <= length of linked list <= 106



Input Format

First argument is the head pointer of the linked list.



Output Format

Return the head pointer of the linked list after removing all duplicates.



Example Input

Input 1:

 1->1->2
Input 2:

 1->1->2->3->3


Example Output

Output 1:

 1->2
Output 2:

 1->2->3


Example Explanation

Explanation 1:

 Each element appear only once in 1->2.
 */

public class RemoveLinkedList {
    public static void main(String[] args) {
        RemoveLinkedList delete = new RemoveLinkedList();
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(3);

        head = delete.removeDuplicateNode(head);
        ListNode temp = head;
        while(temp.next!=null){
            System.out.println(temp.val + "->");
            temp = temp.next;
        }
        System.out.println("Null");
    }



    private ListNode removeDuplicateNode(ListNode head) {
        if(head ==null || head.next==null)
            return head;
        ListNode temp = head;
        while(temp != null && temp.next!=null){
            if(temp.val == temp.next.val){
                temp.next = temp.next.next;
            }else {
                temp = temp.next;
            }

        }
        return head;
    }
}
