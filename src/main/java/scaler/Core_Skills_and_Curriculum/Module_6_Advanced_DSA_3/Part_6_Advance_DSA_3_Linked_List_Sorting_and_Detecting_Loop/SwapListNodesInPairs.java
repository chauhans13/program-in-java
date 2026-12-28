package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_6_Advance_DSA_3_Linked_List_Sorting_and_Detecting_Loop;

/*
Q1. Swap List Nodes in pairs
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a linked list A, swap every two adjacent nodes and return its head.



NOTE: Your algorithm should use only constant space. You may not modify the values in the list; only nodes themselves can be changed.





Problem Constraints

1 <= |A| <= 106



Input Format

The first and the only argument of input contains a pointer to the head of the given linked list.



Output Format

Return a pointer to the head of the modified linked list.



Example Input

Input 1:

 A = 1 -> 2 -> 3 -> 4
Input 2:

 A = 7 -> 2 -> 1


Example Output

Output 1:

 2 -> 1 -> 4 -> 3
Output 2:

 2 -> 7 -> 1


Example Explanation

Explanation 1:

 In the first example (1, 2) and (3, 4) are the adjacent nodes. Swapping them will result in 2 -> 1 -> 4 -> 3
Explanation 2:

 In the second example, 3rd element i.e. 1 does not have an adjacent node, so it won't be swapped.
 */
public class SwapListNodesInPairs {
    public static void main(String[] args) {
        SwapListNodesInPairs pairs = new SwapListNodesInPairs();
        ListNode head = new ListNode(3);
        head.next = new ListNode(4);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);
        System.out.println("Return a pointer to the head of the modified linked list.");
        System.out.println(pairs.swapPairs(head));
    }
        public ListNode swapPairs(ListNode head) {
            ListNode dummy = new ListNode(0);
            dummy.next = head;
            ListNode point = dummy;
            while(point.next != null && point.next.next != null){
               // identify nodes to swap
                ListNode swap1 = point.next;
                ListNode swap2 = point.next.next;
                // actual swap happening
                swap1.next = swap2.next;
                swap2.next = swap1;
                // moving pointers to next nodes for swap
                point.next = swap2;
                point = swap1;
            }
        return dummy.next;



        /*if(head == null || head.next == null)
            return head;
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast!=null && fast.next!=null){
            swapNodeValues(slow,fast);
            slow = slow.next;
            fast = fast.next.next;

        }
        if(fast != null) {
            swapNodeValues(slow, fast);
        }
        return head;*/
        }
    public void swapNodeValues(ListNode fn, ListNode sn) {
        int temp = fn.val;
        fn.val = sn.val;
        sn.val = temp;
    }
}
