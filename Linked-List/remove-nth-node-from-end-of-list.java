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
        ListNode curr = head;
        int cnt = 0;
        while(curr != null){
            cnt++;
            curr = curr.next;
        }
        // System.out.println(cnt);
        int[] a = new int[cnt];
        curr = head;
        int i=0;
        while(i<cnt){
            a[i++] = curr.val;
            curr = curr.next;
        }
        // System.out.println(Arrays.toString(a));
        curr = head;
        if (cnt == 1 && n == 1) return null;
        
        curr = head;
        ListNode prev = null;
        
        for(int j = 0; j < cnt; j++){
            if(j == cnt - n) continue; 
            
            curr.val = a[j];
            prev = curr;
            curr = curr.next;
        }
        
        if (prev != null) {
            prev.next = null;
        }
        
        return head;
    }
}
