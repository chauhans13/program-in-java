package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_3_Advance_DSA_4_LabSessionOnHeapsAndGreedy;

import org.w3c.dom.NodeList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

/*
Q2. Merge K Sorted Lists
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a list containing head pointers of N sorted linked lists.
Merge these given sorted linked lists and return them as one sorted list.



Problem Constraints

1 <= total number of elements in given linked lists <= 100000



Input Format

The first and only argument is a list containing N head pointers.



Output Format

Return a pointer to the head of the sorted linked list after merging all the given linked lists.



Example Input

Input 1:

 1 -> 10 -> 20
 4 -> 11 -> 13
 3 -> 8 -> 9
Input 2:

 10 -> 12
 13
 5 -> 6


Example Output

Output 1:

 1 -> 3 -> 4 -> 8 -> 9 -> 10 -> 11 -> 13 -> 20
Output 2:

 5 -> 6 -> 10 -> 12 ->13


Example Explanation

Explanation 1:

 The resulting sorted Linked List formed after merging is 1 -> 3 -> 4 -> 8 -> 9 -> 10 -> 11 -> 13 -> 20.
Explanation 2:

 The resulting sorted Linked List formed after merging is 5 -> 6 -> 10 -> 12 ->13.

 */
class ListNode {
    public int val;
      public ListNode next;
      ListNode(int x) { val = x; next = null; }
  }
public class MergeKSortedLists {
   public static void main(String[] args) {
        MergeKSortedLists kSortedLists = new MergeKSortedLists();
        System.out.println("Return a pointer to the head of the sorted linked list after merging all the given linked lists.");
        ArrayList<ListNode> arr = new ArrayList<>();
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(10);
        head1.next.next = new ListNode(20);
        ListNode head2 = new ListNode(4);
        head2.next = new ListNode(11);
        head2.next.next = new ListNode(13);
        ListNode head3 = new ListNode(3);
        head3.next = new ListNode(8);
        head3.next.next = new ListNode(9);
        arr.add(head1);
        arr.add(head2);
        arr.add(head3);
        kSortedLists.mergeKLists(arr);
    }
    public ListNode mergeKLists(ArrayList<ListNode> a) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>(new Comparator<ListNode>(){
            @Override
            public int compare(ListNode o1, ListNode o2) {
                return o1.val - o2.val;
            }
        });
        for(int i = 0; i < a.size(); i++) {
            pq.add(a.get(i));
        }
        ListNode head = pq.peek();
        ListNode tail = pq.remove();
        if(tail.next!=null){
            pq.add(tail.next);
        }
        while(!pq.isEmpty()){
            tail.next = pq.remove();
            if(tail.next.next!=null){
                pq.add(tail.next.next);
            }
            tail = tail.next;
        }
        return head;
    }
}
