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

class Solution { // 0 -> 1 -> 2 -> null
    public ListNode reverseList(ListNode head) { // 0 | 1 | 2
        if (head == null || head.next == null) {
            return head;
        }
        ListNode node = reverseList(head.next); // (1) (2) // 2
        head.next.next = head;
        head.next = null;
        return node;
    }
}
