package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_6_Advance_DSA_3_Linked_List_Sorting_and_Detecting_Loop;
/*
Q2. Reorder List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a singly linked list A

 A: A0 → A1 → … → An-1 → An
reorder it to:

 A0 → An → A1 → An-1 → A2 → An-2 → …
You must do this in-place without altering the nodes' values.



Problem Constraints

1 <= |A| <= 106



Input Format

The first and the only argument of input contains a pointer to the head of the linked list A.



Output Format

Return a pointer to the head of the modified linked list.



Example Input

Input 1:

 A = [1, 2, 3, 4, 5]
Input 2:

 A = [1, 2, 3, 4]


Example Output

Output 1:

 [1, 5, 2, 4, 3]
Output 2:

 [1, 4, 2, 3]


Example Explanation

Explanation 1:

 The array will be arranged to [A0, An, A1, An-1, A2].
Explanation 2:

 The array will be arranged to [A0, An, A1, An-1, A2].
 */
public class ReorderList {
    public static void main(String[] args) {
        ReorderList reorderList = new ReorderList();
        ListNode head = new ListNode(3);
        head.next = new ListNode(4);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);
        System.out.println("Return a pointer to the head of the modified linked list.");
        System.out.println(reorderList.reorderList(head));
    }
    public ListNode reorderList(ListNode A) {
        if(A == null || A.next == null || A.next.next == null) return A;
        ListNode mid = middle(A);
        ListNode B_reversed = reverse(mid.next);
        mid.next = null;
        ListNode head = join(A, B_reversed);
        return head;
    }

    private ListNode middle(ListNode A) {
        ListNode slow = A;
        ListNode fast = A;
        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private ListNode reverse(ListNode A) {
        ListNode prev = null;
        ListNode curr = A;
        while(curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }

    private ListNode join(ListNode A, ListNode B) {
        ListNode p1 = A;
        ListNode p2 = B;
        while(p1 != null) {
            ListNode p3 = p1.next;
            p1.next = p2;
            if(p2 != null) {
                ListNode p4 = p2.next;
                p2.next = p3;
                p2 = p4;
            }
            p1 = p3;
        }
        return A;
    }

}
