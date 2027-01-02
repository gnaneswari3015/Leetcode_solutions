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
    public ListNode deleteMiddle(ListNode head) {
        ListNode x=head;
        int c=0;
        while(x!=null){
            c++;
            x=x.next;
        }
        
        int n=c/2;
        x=head;
        if(n==0){
            head=null;
            return head;
        }
        else if(n==1){
            ListNode y=x.next;
            x.next=y.next;
            return head;
        }
        else{
        while(n-1>0){
            x=x.next;
            n--;
        }
         ListNode y=x.next;
         x.next=y.next;
         y.next=null;
        }
         return head;
    }
}