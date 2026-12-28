package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_13_Advance_DSA_Classes_Objects_LinkedListIntroduction;



/*
Q5. Print Linked List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given A which is the head of a linked list. Print the linked list in space separated manner.

Note : The last node value must also be succeeded by a space and after printing the entire list you should print a new line



Problem Constraints

1 <= size of linked list <= 105

1 <= value of nodes <= 109



Input Format

The first argument A is the head of a linked list.


Output Format

You dont need to return anything


Example Input

Input 1:
A = 1 -> 2 -> 3
Input 2:
A = 4 -> 3 -> 2 -> 1


Example Output

Output 1:
1 2 3
Output 2:
4 3 2 1


Example Explanation

For Input 1:
We print the given linked list
For Input 2:
We print the given linked list
 */
class ListNode1{
    int val;
    ListNode1 next;
    ListNode1(int val){
        this.val = val;
        this.next = null;
    }
}
public class PrintLinkedList {

    public static void main(String[] args) {
        PrintLinkedList print = new PrintLinkedList();
        /*ListNode1 head = new ListNode1(1);
        head.next = new ListNode1(2);
        head.next.next = new ListNode1(3);*/
        ListNode1 head = new ListNode1(6);
        head.next = new ListNode1(3);
        head.next.next = new ListNode1(3);
        head.next.next.next = new ListNode1(6);
        head.next.next.next.next = new ListNode1(7);
        head.next.next.next.next.next = new ListNode1(8);
        head.next.next.next.next.next.next = new ListNode1(7);
        head.next.next.next.next.next.next.next = new ListNode1(3);
        head.next.next.next.next.next.next.next.next = new ListNode1(7);

        print.printList(head);
    }

    private void printList(ListNode1 head) {
        ListNode1 temp = head;
        while(temp!=null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
