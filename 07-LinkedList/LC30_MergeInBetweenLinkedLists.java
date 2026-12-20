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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode curr1 = list2;
        while(curr1.next != null){
            curr1 = curr1.next;
        }
        ListNode curr = list1;
        int count = 0;
        ListNode hold = null;
        ListNode hold2 = null;
        while(curr != null){
            if(count == a - 1){
                hold = curr;
            }
            if(count == b + 1){
                hold2 = curr;
            }
            count++;
            curr = curr.next;
        }
        hold.next = list2;
        curr1.next = hold2;
        return list1;
    }
}