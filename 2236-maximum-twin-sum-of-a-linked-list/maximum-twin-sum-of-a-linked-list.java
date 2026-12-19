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
    public int pairSum(ListNode head) {
        ListNode i=head;
        ListNode j=head;
        ListNode prev=null;
        while(j!=null && j.next!=null){
            prev=i;
            i=i.next;
            j=j.next.next;
        }
        ListNode next=null;
        prev=prev.next;
        ListNode bef=null;
        while(prev!=null){
            next=prev.next;
            prev.next=bef;
            bef=prev;
            prev=next;
        }
        int sum=0;
        while(bef!=null){
            sum=Math.max(bef.val+head.val,sum);
            bef=bef.next;
            head=head.next;
        }
        return sum;
    }
}