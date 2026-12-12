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

/*                tmp
<- 1 <- 2 <- 3  4, head = 1
             l  r

1 -> null
|           |

null
*/

class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return head;
        }
        ListNode l = null;
        ListNode r = head;
        while(r != null) {
            ListNode tmp = r.next; //2
            r.next = l; // null
            l = r; //1
            r = tmp; // 2
        }
        return l;
    }
}
