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
        ListNode x=head;
        ListNode y=null;
        while(x!=null){
            ListNode v=x.next;
            x.next=y;
            y=x;
            x=v;
        }
        head=y;
        return head;
    }
}