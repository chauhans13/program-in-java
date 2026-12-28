package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_6_Advance_DSA_3_Linked_List_Sorting_and_Detecting_Loop;
/*
Q2. Merge Two Sorted Lists
Solved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Merge two sorted linked lists, A and B, and return it as a new list.




The new list should be made by splicing together the nodes of the first two lists and should also be sorted.






Problem Constraints

0 <= |A|, |B| <= 105



Input Format

The first argument of input contains a pointer to the head of linked list A.

The second argument of input contains a pointer to the head of linked list B.



Output Format

Return a pointer to the head of the merged linked list.



Example Input

Input 1:

 A = 5 -> 8 -> 20
 B = 4 -> 11 -> 15
Input 2:

 A = 1 -> 2 -> 3
 B = Null


Example Output

Output 1:

 4 -> 5 -> 8 -> 11 -> 15 -> 20
Output 2:

 1 -> 2 -> 3


Example Explanation

Explanation 1:

 Merging A and B will result in 4 -> 5 -> 8 -> 11 -> 15 -> 20
Explanation 2:

 We don't need to merge as B is empty.
 */
public class MergeTwoSortedLists {
    public static void main(String[] args) {
        MergeTwoSortedLists mergeTwoSortedLists = new MergeTwoSortedLists();
        ListNode h1 = new ListNode(3);
        h1.next = new ListNode(4);
        h1.next.next = new ListNode(2);
        h1.next.next.next = new ListNode(1);
        ListNode h2 = new ListNode(5);
        h2.next = new ListNode(8);
        h2.next.next = new ListNode(7);
        h2.next.next.next = new ListNode(6);
        System.out.println("Return a pointer to the head of the merged linked list.");
        System.out.println(mergeTwoSortedLists.mergeTwoLists(h1,h2));
    }

    public ListNode mergeTwoLists(ListNode h1, ListNode h2) {
        ListNode dt = new ListNode(-1);
        ListNode dh = dt;
        while(h1!=null && h2!=null){
            if(h1.val<=h2.val){
                dt.next = h1;
                h1 = h1.next;
                dt = dt.next;

            }else{
                dt.next = h2;
                h2 = h2.next;
                dt = dt.next;
            }
        }
        if(h1==null){
            dt.next = h2;
        }else{
            dt.next = h1;
        }
        return dh.next;
    }
}
