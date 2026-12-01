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
        /*
            Okay so the goal is to reverse the contents of the singly linked list
             and return the new list.
             First consideration in my mind is...
             Does it want us to mutate or assemble a new linked list and return that?
             But we can use a for loop to create a new list decrement the index while adding that
             element to the new list.
             3:15
        */
        LinkedList<Integer> linkedList = new LinkedList<>();
        ListNode current = head;
        int count = 0;

        while (current != null) {
            linkedList.add(count++, current.val);
            current = current.next;

        }

        count--;
        ListNode reversedHead = new ListNode(0);
        ListNode currentPlus = reversedHead;


        for (int i = count; i >= 0; i--) {
            currentPlus.next = new ListNode(linkedList.get(i));
            currentPlus = currentPlus.next;
        }

        ListNode headEx = reversedHead.next;


        return headEx;
    
    }
}
