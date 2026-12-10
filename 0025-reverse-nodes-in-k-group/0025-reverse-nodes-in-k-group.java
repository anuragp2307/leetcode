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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null || k==1){
            return head;
        }
        ListNode groupEnd=head;
        for(int i=1;i<k;i++){
            groupEnd=groupEnd.next;
            if(groupEnd==null){
                return head;
            }
        }
        ListNode nextGroupStart=groupEnd.next;
        ListNode newHead=reverseRange(head,nextGroupStart);
        head.next=reverseKGroup(nextGroupStart,k);
        return newHead;
        

    }
    private ListNode reverseRange(ListNode start, ListNode stop) {
        ListNode prev = stop;
        ListNode curr = start;

        while (curr != stop) {
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        return prev;
    }
}