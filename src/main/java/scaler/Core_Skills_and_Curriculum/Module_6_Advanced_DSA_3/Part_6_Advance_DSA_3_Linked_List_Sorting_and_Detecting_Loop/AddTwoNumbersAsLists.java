package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_6_Advance_DSA_3_Linked_List_Sorting_and_Detecting_Loop;
/*
Q3. Add Two Numbers as Lists
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given two linked lists, A and B, representing two non-negative numbers.



The digits are stored in reverse order, and each of their nodes contains a single digit.

Add the two numbers and return it as a linked list.





Problem Constraints

1 <= |A|, |B| <= 105



Input Format

The first argument of input contains a pointer to the head of linked list A.

The second argument of input contains a pointer to the head of linked list B.



Output Format

Return a pointer to the head of the required linked list.



Example Input

Input 1:


 A = [2, 4, 3]
 B = [5, 6, 4]
Input 2:


 A = [9, 9]
 B = [1]


Example Output

Output 1:


 [7, 0, 8]
Output 2:


 [0, 0, 1]


Example Explanation

Explanation 1:

 A = 342 and B = 465. A + B = 807.
Explanation 2:

 A = 99 and B = 1. A + B = 100.
 */
public class AddTwoNumbersAsLists {
    public static void main(String[] args) {
        AddTwoNumbersAsLists addTwoNumbersAsLists = new AddTwoNumbersAsLists();
        ListNode h1 = new ListNode(3);
        h1.next = new ListNode(4);
        h1.next.next = new ListNode(2);
        h1.next.next.next = new ListNode(1);
        ListNode h2 = new ListNode(5);
        h2.next = new ListNode(8);
        h2.next.next = new ListNode(7);
        h2.next.next.next = new ListNode(6);
        System.out.println("Return a pointer to the head of the required linked list.");
        System.out.println(addTwoNumbersAsLists.addTwoNumbers(h1,h2));
    }
    public ListNode addTwoNumbers(ListNode A, ListNode B) {
        ListNode Head = new ListNode(-1);
        ListNode tail = Head;
        int carry = 0;

        while(A!=null || B!=null || carry > 0){
            int sum = (A == null ? 0 : A.val) + (B == null ? 0 : B.val) + carry;

            int stay = sum % 10;
            carry = sum / 10;

            tail.next = new ListNode(stay);
            tail = tail.next;

            A = (A == null ? null : A.next);
            B = (B == null ? null : B.next);

        }

        return Head.next;
    }


}
