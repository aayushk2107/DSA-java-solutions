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
    public ListNode removeNodes(ListNode head) {
        Stack<Integer> s1 = new Stack<>();
        List<Integer> l1 = new ArrayList<>();
        ListNode curr = head;
        while(curr != null){
            l1.add(curr.val);
            curr = curr.next;
        }
        for(int i = 0; i < l1.size(); i++){
            while(!s1.isEmpty() && l1.get(i) > s1.peek()){
                s1.pop();
            }
            s1.push(l1.get(i));
        }
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        while(!s1.isEmpty()){
            ListNode yoooDude = new ListNode(s1.pop());
            tail.next = yoooDude;
            tail = tail.next;
        }
        tail.next = null;
        ListNode prev = null;
        curr = dummy.next;
        ListNode next = curr;
        while(curr != null){
            next = next.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}