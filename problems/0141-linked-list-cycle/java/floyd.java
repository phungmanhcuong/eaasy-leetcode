class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; // one step
            fast = fast.next.next; // two steps
            if (slow == fast) {
                return true; // the fast pointer caught up from behind: both are inside a cycle
            }
        }
        return false; // the fast pointer reached the end
    }
}
