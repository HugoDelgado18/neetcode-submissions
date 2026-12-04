/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return head;
        }

        ListNode current = head;
        ListNode rev = null;

        while (current != null) {
            ListNode tempNode = current.next;
            // tempNode = 1 --> 2 --> 3 
            current.next = rev;
            // current.next = null -->
            rev = current;
            // rev = 0 --> null;
            current = tempNode;
            // current = 1 --> 2 --> 3 
            // System.out.println(current.val);
        }

        head = rev;
        return head;
    }
}
