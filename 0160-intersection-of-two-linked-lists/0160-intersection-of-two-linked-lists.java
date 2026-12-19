/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
https://assets.leetcode.com/uploads/2021/03/05/160_example_1_1.png$0 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        int len1 = 0, len2 = 0;

        ListNode temp1 = headA;
        ListNode temp2 = headB;
        
        while(temp1 != null){
            len1++;
            temp1 = temp1.next; 
        }

        while(temp2 != null){
            len2++;
            temp2 = temp2.next;
        }

        int diff = Math.abs(len1 - len2);


        if(len1 > len2){
            while(diff-- > 0){
                headA = headA.next;
            }
        }else {
            while(diff-- > 0){
                headB = headB.next;
            }
        }

        while(headA != null && headB != null){

            if(headA == headB){
                return headA;
            }

            headA = headA.next;
            headB = headB.next;
        }
        
        return null;
    }
}