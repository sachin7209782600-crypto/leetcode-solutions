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
    public ListNode mergeNodes(ListNode head) {
      ListNode wow=new ListNode(0);
      ListNode temp=wow;
      int sum=0;
      head=head.next;
      while(head!=null)
      {
       if(head.val==0)
       {
        temp.next=new ListNode(sum);
        sum=0;
        temp=temp.next;
       }
       sum+=head.val;
       head=head.next;
      }
      return wow.next;
    }
}
