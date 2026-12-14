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
        // 1 -> 2 -> 3 -> null
        // 1 -> null
        // null
        if (head == null) {
            return head;
        }
        
        ListNode newHead = head.next; //1
        head.next = null;
        while(newHead != null) { // 3
            ListNode tmp = newHead.next; // null
            newHead.next = head; // 3 -> 2 -> 1 -> 0
            head = newHead; // 2
            newHead = tmp; // 3
        }
        return head;
    }
}
