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
public class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode before = new ListNode(0);
        ListNode after = new ListNode(0);
        ListNode beforecurr = before;
        ListNode aftercurr = after;
        
        while(head != null) {
            if(head.val < x) {
                beforecurr.next = head;
                beforecurr = beforecurr.next;
            } else {
                aftercurr.next = head;
                aftercurr = aftercurr.next;
            }
            head = head.next;
        }
        
        aftercurr.next = null;
        beforecurr.next = after.next;
        
        return before.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna