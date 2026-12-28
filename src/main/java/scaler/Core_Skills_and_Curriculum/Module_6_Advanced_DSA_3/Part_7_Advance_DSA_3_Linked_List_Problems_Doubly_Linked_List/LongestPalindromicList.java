package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_7_Advance_DSA_3_Linked_List_Problems_Doubly_Linked_List;
/*
Q2. Longest Palindromic List
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a linked list of integers. Find and return the length of the longest palindrome list that exists in that linked list.

A palindrome list is a list that reads the same backward and forward.

Expected memory complexity : O(1)



Problem Constraints

1 <= length of the linked list <= 2000

1 <= Node value <= 100



Input Format

The only argument given is head pointer of the linked list.



Output Format

Return the length of the longest palindrome list.



Example Input

Input 1:

 2 -> 3 -> 3 -> 3
Input 2:

 2 -> 1 -> 2 -> 1 ->  2 -> 2 -> 1 -> 3 -> 2 -> 2


Example Output

Output 1:

 3
Output 2:

 5


Example Explanation

Explanation 1:

 3 -> 3 -> 3 is largest palindromic sublist
Explanation 2:

 2 -> 1 -> 2 -> 1 -> 2 is largest palindromic sublist.
 */
public class LongestPalindromicList {
    public static void main(String[] args) {
        LongestPalindromicList longestPalindromicList = new LongestPalindromicList();
        ListNode head = new ListNode(2);
        head.next = new ListNode(3);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(3);
     /*   head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(2);*/

        System.out.println("Return the length of the longest palindrome list..=");
        System.out.println(longestPalindromicList.findLengthOfLongestPalindrome(head));
    }

    private int findLengthOfLongestPalindrome(ListNode head) {
        int ans = 1;
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null){
            //reverse from curr onwards
            ListNode right = curr.next;
            curr.next = prev;
            // if length is Old
            int length = 1+2* (getCurrentLength(prev,right));
            ans = Math.max(ans,length);
            // if lenght is Evne
            length =2* (getCurrentLength(curr,right));
            ans = Math.max(ans,length);

           prev = curr;
           curr = right;
        }
        return ans;
    }

    private int getCurrentLength(ListNode left, ListNode right) {
        int count = 0;
        while(left!=null && right!=null){
            if(left.val != right.val)
                break;
            count++;
            left = left.next;
            right = right.next;

        }
        return count;
    }
}
