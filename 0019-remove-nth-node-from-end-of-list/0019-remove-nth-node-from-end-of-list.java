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
         ListNode x=head;
        int sz=0;
        while(x!=null){
            x=x.next;
            sz++;
        }
        x=head;
         if(head==null){
            return head;
         }
         int i=sz-n;
         if(i==0){
            head=head.next;
            x.next=null;
            return head;
         }
          if(i==1){
            ListNode y=x.next;
            x.next=y.next;
            return head;
          } 
          
         if(i>1){
            while(i-1>0){
                x=x.next;
                i--;
            }
            ListNode y=x.next;
            x.next=y.next;
            y.next=null;
         }
        return head;
    }
}