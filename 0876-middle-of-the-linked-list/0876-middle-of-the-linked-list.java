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
    public ListNode middleNode(ListNode head) {
        ListNode x=head;
        int cnt=0;
        while(x!=null){
            x=x.next;
            cnt++;
        }
        int n=cnt/2;
        x=head;
        while(n>0){
            x=x.next;
            n--;
        }
        return x;
    }
}