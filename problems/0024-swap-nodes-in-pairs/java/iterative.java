class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy; // the node in front of the pair being swapped
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;
            // prev -> first -> second -> rest   becomes   prev -> second -> first -> rest
            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first; // first is now the last node of the swapped pair
        }
        return dummy.next;
    }
}
