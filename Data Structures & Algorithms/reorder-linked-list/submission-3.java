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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        fast = slow.next;
        slow.next = null;
        slow = head;

        ListNode prev = null;
        while (fast != null){
            ListNode next = fast.next;
            fast.next = prev;
            prev = fast;
            fast = next;
        }

        fast = prev;
        while (fast != null){
            ListNode slowNext = slow.next;
            ListNode fastNext = fast.next;
            slow.next = fast;
            fast.next = slowNext;
            slow = slowNext;
            fast = fastNext;
        }

    }
}
/*
null -> 1 -> 2 -> 3 -> null
sf   s   s  f       f
2 -> 4 -> 6 -> 8 -> 10

10 -> 8 -> null
2 -> 4 -> 6
----------------------------
sn = 4 -> 6
fn = 8 -> null
t
null -> 2 -> 4 -> 6

        t
null -> 2 -> 4 -> 6

        t
null -> 2 -> 10 -> 8 -> null

             t
null -> 2 -> 10 -> 8 -> null

----------------------------
sn = 6 -> null
fn = null
             t
null -> 2 -> 10 -> 8 -> null

             t
null -> 2 -> 10 -> 4 -> 6 -> null

                   t
null -> 2 -> 10 -> 4 -> 6 -> null


                   t
null -> 2 -> 10 -> 4 -> 8 -> null






*/