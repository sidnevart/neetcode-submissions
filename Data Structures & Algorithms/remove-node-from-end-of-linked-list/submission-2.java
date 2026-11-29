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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode cur = head;
        ListNode dummy = new ListNode();
        dummy.next = cur;
        int idx = 0;
        while (cur != null){
            idx++;
            cur = cur.next;
        }
        int size = idx;
        idx = 1;
        cur = dummy.next;
        ListNode prev = null;
        while(cur != null){
            if (size - idx + 1 == n){
                if (prev == null){
                    dummy.next = cur.next;
                    break;
                } 
                prev.next = cur.next;
            }
            prev = cur;
            cur = cur.next;
            idx++;
        }

        return dummy.next;
    }
}
