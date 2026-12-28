package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_7_Advance_DSA_3_Linked_List_Problems_Doubly_Linked_List;

import scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_14_Advance_DSA_LinkedListBasicProblems.ListNodes;

/*
Q1. Partition List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a linked list A and a value B, partition it such that all nodes less than B come before nodes greater than or equal to B.

You should preserve the original relative order of the nodes in each of the two partitions.



Problem Constraints

1 <= |A| <= 106

1 <= A[i], B <= 109



Input Format

The first argument of input contains a pointer to the head to the given linked list.

The second argument of input contains an integer, B.



Output Format

Return a pointer to the head of the modified linked list.



Example Input

Input 1:

A = [1, 4, 3, 2, 5, 2]
B = 3
Input 2:

A = [1, 2, 3, 1, 3]
B = 2


Example Output

Output 1:

[1, 2, 2, 4, 3, 5]
Output 2:

[1, 1, 2, 3, 3]


Example Explanation

Explanation 1:

 [1, 2, 2] are less than B wheread [4, 3, 5] are greater than or equal to B.
Explanation 2:

 [1, 1] are less than B wheread [2, 3, 3] are greater than or equal to B.
 */
public class PartitionList {
    public static void main(String[] args) {

        PartitionList partitionList = new PartitionList();
        ListNode head = new ListNode(1);
        head.next = new ListNode(4);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(2);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(2);
        int B = 3;
        System.out.println("Return a pointer to the head of the modified linked list.=");
        System.out.println(partitionList.partition(head,B));
    }
    public ListNode partition(ListNode head, int B) {
        ListNode curr = head;
        ListNode less = new ListNode(-1);
        ListNode l1 = less;
        ListNode great = new ListNode(-1);
        ListNode g1 = great;
        while(curr!=null){
            if(curr.val<B){
                less.next = curr;
                less = less.next;

            }
            else {
                great.next = curr;
                great = great.next;
            }
            curr = curr.next;
        }
        great.next = null;
        less.next = g1.next;
        return l1.next;
    }
}
