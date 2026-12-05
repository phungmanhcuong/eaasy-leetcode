class Solution {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head; // nothing or a single node: no pair
        }
        ListNode second = head.next;
        head.next = swapPairs(second.next); // the first node goes behind the swapped rest
        second.next = head;
        return second;
    }
}
