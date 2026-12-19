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
    public int[] nextLargerNodes(ListNode head) {
        Stack<Integer> s1 = new Stack<>();
        List<Integer> ans = new ArrayList<>();
        ListNode curr = head;
        while(curr != null){
            ans.add(curr.val);
            curr = curr.next;
        }
        int [] arr = new int[ans.size()];
        for(int i = 0; i < ans.size(); i++){
            int element = ans.get(i);
            while(!s1.isEmpty() && element > ans.get(s1.peek())){
                int index = s1.pop();
                arr[index] = element;
            }
            s1.push(i);
        }
        return arr;
    }
}