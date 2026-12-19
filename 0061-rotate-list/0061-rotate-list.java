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
    public ListNode rotateRight(ListNode head, int k) {
          if (head == null || head.next == null || k == 0) {
            return head;
        }
        int l = 0;
        ListNode temp = head;
        while(temp != null){
            l++;
            temp = temp.next;
        }

        k = k % l;
        if (k == 0) return head;
        ListNode first = head;
        for(int i = 1; i < l - k; i++){
            first = first.next;
        }
        ListNode newhead = first.next;
        if (newhead == null) return head;
        first.next = null;

        ListNode second = newhead;
        while(second.next != null){
            second = second.next;
        }

        second.next = head;
        
        return newhead;
    }
}