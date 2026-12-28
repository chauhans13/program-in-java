package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_6_Advance_DSA_3_Linked_List_Sorting_and_Detecting_Loop;
/*
Q1. Sort List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Sort a linked list, A in O(n log n) time.



Problem Constraints

0 <= |A| = 105



Input Format

The first and the only arugment of input contains a pointer to the head of the linked list, A.



Output Format

Return a pointer to the head of the sorted linked list.



Example Input

Input 1:

A = [3, 4, 2, 8]
Input 2:

A = [1]


Example Output

Output 1:

[2, 3, 4, 8]
Output 2:

[1]


Example Explanation

Explanation 1:

 The sorted form of [3, 4, 2, 8] is [2, 3, 4, 8].
Explanation 2:

 The sorted form of [1] is [1].
 */
class ListNode {
    public int val;
    public ListNode next;
    ListNode(int x) { val = x; next = null; }
}
public class SortList {
    public static void main(String[] args) {
        SortList sortList = new SortList();
        ListNode head = new ListNode(3);
        head.next = new ListNode(4);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);
        System.out.println("Return a pointer to the head of the sorted linked list.");
        System.out.println(sortList.sortList(head));

    }

    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode mid = getMiddleNode(head);
        ListNode h2 = mid.next;
        mid.next = null;
       /* ListNode fn = sortList(head);
        ListNode sh = sortList(h2);
        return merge2SortedList(fn,sh);*/
        head = sortList(head);
        h2 = sortList(h2);
        return merge2SortedList(head,h2);
    }
    private ListNode getMiddleNode(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    private ListNode merge2SortedList(ListNode h1, ListNode h2) {
        if(h1 == null)return h2;
        if(h2 == null)return h1;
        ListNode dt = new ListNode(-1);
        ListNode dh = dt;
        while (h1!=null && h2!=null){
            if(h1.val <= h2.val){
                dt.next = h1;
                h1 = h1.next;
                dt = dt.next;
            }else{
                dt.next = h2;
                h2 = h2.next;
                dt = dt.next;
            }
        }
        if(h1 == null)
            dt.next = h2;
        if(h2 == null)
            dt.next = h1;

        return dh.next;
    }

}
