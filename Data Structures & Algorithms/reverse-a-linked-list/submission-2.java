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
            current.next = rev;
            rev = current;
            current = tempNode;
        }
        
        return rev;
    }
}
