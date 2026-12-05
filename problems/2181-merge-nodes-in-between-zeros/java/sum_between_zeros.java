class Solution {
    public ListNode mergeNodes(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int sum = 0;
        for (ListNode cur = head.next; cur != null; cur = cur.next) { // skip the first 0
            if (cur.val == 0) {
                tail.next = new ListNode(sum); // one node per stretch between zeros
                tail = tail.next;
                sum = 0;
            } else {
                sum += cur.val;
            }
        }
        return dummy.next;
    }
}
