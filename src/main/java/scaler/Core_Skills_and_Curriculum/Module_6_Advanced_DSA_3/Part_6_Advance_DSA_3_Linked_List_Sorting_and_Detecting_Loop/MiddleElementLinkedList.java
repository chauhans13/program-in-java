package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_6_Advance_DSA_3_Linked_List_Sorting_and_Detecting_Loop;
/*
Q4. Middle element of linked list
Solved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a linked list of integers, find and return the middle element of the linked list.



NOTE: If there are N nodes in the linked list and N is even then return the (N/2 + 1)th element.





Problem Constraints

1 <= length of the linked list <= 100000

1 <= Node value <= 109



Input Format

The only argument given head pointer of linked list.



Output Format

Return the middle element of the linked list.



Example Input

Input 1:

 1 -> 2 -> 3 -> 4 -> 5
Input 2:

 1 -> 5 -> 6 -> 2 -> 3 -> 4


Example Output

Output 1:

 3
Output 2:

 2


Example Explanation

Explanation 1:

 The middle element is 3.
Explanation 2:

 The middle element in even length linked list of length N is ((N/2) + 1)th element which is 2.
 */
public class MiddleElementLinkedList {
    public static void main(String[] args) {
        MiddleElementLinkedList middleElementLinkedList = new MiddleElementLinkedList();
        ListNode head = new ListNode(3);
        head.next = new ListNode(4);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);
        System.out.println("Return the middle element of the linked list.");
        System.out.println(middleElementLinkedList.getMiddle(head));
    }
    public int getMiddle(ListNode A) {
        ListNode slow = A;
        ListNode fast = A;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.val;
    }
}
