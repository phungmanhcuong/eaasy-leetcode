class Solution {
    public boolean isPalindrome(ListNode head) {
        // 1. the middle: slow ends at the last node of the first half
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // 2. reverse the second half
        ListNode second = reverse(slow.next);
        // 3. compare the first half with the reversed second half
        boolean same = true;
        ListNode a = head;
        ListNode b = second;
        while (b != null) { // the second half is never longer than the first
            if (a.val != b.val) {
                same = false;
                break;
            }
            a = a.next;
            b = b.next;
        }
        // 4. put the list back as it was
        slow.next = reverse(second);
        return same;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) {
            ListNode next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }
}
