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
    public void reorderList(ListNode head) {
        solve(head, head.next);
    }
    private ListNode solve(ListNode root, ListNode curr){
        if(curr == null) return root;

        root = solve(root, curr.next);
        if(root == null) return null;
        ListNode tmp = null;
        if(root == curr || root.next == curr) {
            curr.next = null;
        }else{
            tmp = root.next;
            root.next = curr;
            curr.next = tmp;
        }
        return tmp;
    }
}
