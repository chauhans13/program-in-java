package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_6_Advance_DSA_3_Linked_List_Sorting_and_Detecting_Loop;
/*
Q3. Remove Loop from Linked List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are using Google Maps to help you find your way around a new place. But, you get lost and end up walking in a circle. Google Maps has a way to keep track of where you've been with the help of special sensors.These sensors notice that you're walking in a loop, and now, Google wants to create a new feature to help you figure out exactly where you started going in circles.

Here's how we can describe the challenge in simpler terms: You have a Linked List A that shows each step of your journey, like a chain of events. Some of these steps have accidentally led you back to a place you've already been, making you walk in a loop. The goal is to find out the exact point where you first started walking in this loop, and then you want to break the loop by not going in the circle just before this point.




Problem Constraints

1 <= number of nodes <= 1000



Input Format

The first of the input contains a LinkedList, where the first number is the number of nodes N, and the next N nodes are the node value of the linked list.
The second line of the input contains an integer which denotes the position of node where cycle starts.



Output Format

return the head of the updated linked list.



Example Input

Input 1:


1 -> 2
^    |
| - -
Input 2:

3 -> 2 -> 4 -> 5 -> 6
          ^         |
          |         |
          - - - - - -


Example Output

Output 1:

 1 -> 2 -> NULL
Output 2:

 3 -> 2 -> 4 -> 5 -> 6 -> NULL


Example Explanation

Explanation 1:

 Chain of 1->2 is broken.
Explanation 2:

 Chain of 4->6 is broken.

 */
public class RemoveLoopFromLinkedList {
    public static void main(String[] args) {
        RemoveLoopFromLinkedList removeLoopFromLinkedList = new RemoveLoopFromLinkedList();
        ListNode head = new ListNode(3);
        head.next = new ListNode(4);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);
        System.out.println("return the head of the updated linked list..");
        System.out.println(removeLoopFromLinkedList.solve(head));
    }
    public ListNode solve(ListNode head) {
        if(head == null){
            return head;
        }
        ListNode slow = head;
        ListNode fast = head;
        boolean isLoop = false;
        while(fast.next!=null && fast.next.next !=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) {
                isLoop = true;
                break;
            }
        }
        //if cycle not present, return the original list
        if(!isLoop){
            return head;
        }
        //getting start of the cycle
        /*ListNode s1 = head;
        ListNode s2 = fast;
        while(s1 != s2){
            s1 = s1.next;
            s2 = s2.next;
        }

        //getting last of the cycle
        ListNode start = s1;
        ListNode last = s1;

        while(last.next != start){
            last = last.next;
        }

        //breaking the cycle
        last.next = null;*/
        while(slow.next != fast.next){
            slow = slow.next;
            fast = fast.next;

        }
       slow.next = null;
        return head;
    }
}
