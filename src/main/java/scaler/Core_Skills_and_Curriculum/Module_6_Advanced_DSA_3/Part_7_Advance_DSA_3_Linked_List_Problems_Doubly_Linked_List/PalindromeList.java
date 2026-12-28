package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_7_Advance_DSA_3_Linked_List_Problems_Doubly_Linked_List;

import scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_14_Advance_DSA_LinkedListBasicProblems.ListNodes;

/*
Q2. Palindrome List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a singly linked list A, determine if it's a palindrome. Return 1 or 0, denoting if it's a palindrome or not, respectively.



Problem Constraints

1 <= |A| <= 105



Input Format

The first and the only argument of input contains a pointer to the head of the given linked list.



Output Format

Return 0, if the linked list is not a palindrome.

Return 1, if the linked list is a palindrome.



Example Input

Input 1:

A = [1, 2, 2, 1]
Input 2:

A = [1, 3, 2]


Example Output

Output 1:

 1
Output 2:

 0


Example Explanation

Explanation 1:

 The first linked list is a palindrome as [1, 2, 2, 1] is equal to its reversed form.
Explanation 2:

 The second linked list is not a palindrom as [1, 3, 2] is not equal to [2, 3, 1].
 */
class ListNode {
     public int val;
     public ListNode next;
     ListNode(int x) { val = x; next = null; }
 }
public class PalindromeList {
    public static void main(String[] args) {
        PalindromeList palindromeList = new PalindromeList();

        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(1);
        System.out.println("Return 0, if the linked list is not a palindrome.\n" +
                "\n" +
                "Return 1, if the linked list is a palindrome.=");
        System.out.println(palindromeList.lPalin(head));
    }
    public int lPalin(ListNode head) {
        ListNode mid = getMiddle(head);
        ListNode second = mid.next;
            mid.next = null;
            second = reversed(second);
            boolean ans = checkEqual(head,second);
        return ans == true?1:0;
    }

    private boolean checkEqual(ListNode first, ListNode second) {
        ListNode p1 = first;
        ListNode p2 = second;
        while(p1!=null && p2!=null){
            if(p1.val != p2.val) {
                return false;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return true;
    }

    private ListNode reversed(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr !=null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }

    private ListNode getMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
