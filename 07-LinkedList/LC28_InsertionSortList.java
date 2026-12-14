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
    public ListNode insertionSortList(ListNode head) {
        ListNode curr = head;
        List<Integer> l1 = new ArrayList<>();
        while(curr != null){
            l1.add(curr.val);
            curr = curr.next;
        }
        Collections.sort(l1);
        ListNode dummy = new ListNode(-1);
        curr = head;
        ListNode tail = dummy;
        for(int i = 0; i < l1.size(); i++){
            ListNode hellYeah = new ListNode(l1.get(i));
            tail.next = hellYeah;
            tail = tail.next;
        }
        tail.next = null;
        return dummy.next;
    }
}