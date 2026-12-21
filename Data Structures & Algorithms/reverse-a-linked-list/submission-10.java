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
        return rev(head);
    }

    // 1 -> null
    // 1 -> 2 -> null
    // null
    private ListNode rev(ListNode head) { //1
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = rev(head.next); //2
        head.next.next = head;
        head.next = null;
        return newHead;
    }
}
