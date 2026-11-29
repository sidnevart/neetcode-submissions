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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode res = new ListNode();
        dummy.next = res;
        int carry = 0;
        while (l1 != null || l2 != null){
            int digit1 = l1 != null ? l1.val : 0;
            int digit2 = l2 != null ? l2.val : 0;
            int sum = digit1 + digit2 +carry;

            if (l1 != null){
                l1 = l1.next;

            }

            if (l2 != null){
                l2 = l2.next;
            }

            if (l1 == null && l2 == null){
                do{
                    ListNode node = new ListNode(sum % 10);
                    res.next = node;
                    res = res.next;
                    sum /= 10;
                } while (sum != 0);
                break;
            }

            carry = sum >= 10 ? 1 : 0;
            ListNode node = new ListNode(sum % 10);
            res.next = node;
            res = res.next;
        }

        return dummy.next.next;
    }
}
