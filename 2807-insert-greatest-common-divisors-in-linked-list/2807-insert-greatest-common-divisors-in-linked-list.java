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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if (head.next == null) return head;
        ListNode node1 = head;
        ListNode node2 = head.next;

        while (node2 != null) {
            int a=node1.val;
            int b=node2.val;
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
                       }
            int gcdValue =a;
            ListNode gcdNode = new ListNode(gcdValue);

            node1.next = gcdNode;
            gcdNode.next = node2;

            node1 = node2;
            node2 = node2.next;
        }

        return head;
    }
}