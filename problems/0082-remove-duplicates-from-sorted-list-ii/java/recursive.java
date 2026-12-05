class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        if (head.val != head.next.val) {
            head.next = deleteDuplicates(head.next); // the head is unique: keep it
            return head;
        }
        ListNode node = head;
        while (node != null && node.val == head.val) {
            node = node.next; // skip the whole run that starts at the head
        }
        return deleteDuplicates(node);
    }
}
