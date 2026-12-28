package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_7_Advance_DSA_3_Linked_List_Problems_Doubly_Linked_List;
/*
Q4. Intersection of Linked Lists
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Write a program to find the node at which the intersection of two singly linked lists, A and B, begins. For example, the following two linked lists:

A:          a1 → a2
                   ↘
                     c1 → c2 → c3
                   ↗
B:     b1 → b2 → b3
NOTE:

If the two linked lists have no intersection at all, return null.
The linked lists must retain their original structure after the function returns.
You may assume there are no cycles anywhere in the entire linked structure.
Your code should preferably run in O(n) time and use only O(1) memory.
The custom input to be given is different than the one explained in the examples. Please be careful.


Problem Constraints

0 <= |A|, |B| <= 106



Input Format

The first argument of input contains a pointer to the head of the linked list A.

The second argument of input contains a pointer to the head of the linked list B.



Output Format

Return a pointer to the node after which the linked list is intersecting.



Example Input

Input 1:

 A = [1, 2, 3, 4, 5]
 B = [6, 3, 4, 5]
Input 2:

 A = [1, 2, 3]
 B = [4, 5]


Example Output

Output 1:

 [3, 4, 5]
Output 2:

 []


Example Explanation

Explanation 1:

 In the first example, the nodes have the same values after 3rd node in A and 2nd node in B. Thus, the linked lists are intersecting after that point.
Explanation 2:

 In the second example, the nodes don't have the same values, thus we can return None/Null.
 */
public class IntersectionOfLinkedLists {
    public static void main(String[] args) {
        IntersectionOfLinkedLists intersection = new IntersectionOfLinkedLists();
        ListNode A = new ListNode(1);
        A.next = new ListNode(2);
        A.next.next = new ListNode(3);
        A.next.next.next = new ListNode(4);
        A.next.next.next = new ListNode(5);

        ListNode B = new ListNode(6);
        B.next = new ListNode(3);
        B.next.next = new ListNode(4);
        B.next.next.next = new ListNode(5);

        System.out.println("Return a pointer to the node after which the linked list is intersecting.=");
        System.out.println(intersection.getIntersectionNode(A,B));
    }

    private ListNode getIntersectionNode(ListNode A, ListNode B) {
        ListNode currA = A;
        ListNode currB = B;
        while(currA!=currB){
            currA = (currA!=null)?currA.next:B;
            currB = (currB!=null)?currB.next:A;
        }
        return currA;
    }
}
