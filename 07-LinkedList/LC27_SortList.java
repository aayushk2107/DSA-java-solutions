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
    public ListNode sortList(ListNode head) {
        List<Integer> l1 = new ArrayList<>();
        ListNode curr = head;
        while(curr != null){
            l1.add(curr.val);
            curr = curr.next;
        }
        Collections.sort(l1);
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        for(int i = 0; i < l1.size(); i++){
            ListNode yooo = new ListNode(l1.get(i));
            tail.next = yooo;
            tail = tail.next;
        }
        tail.next = null;
        return dummy.next;
    }
}