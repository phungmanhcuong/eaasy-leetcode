class Solution {
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode before = head; // the node just before the current group (group 1 never changes)
        for (int size = 2; before.next != null; size++) {
            int len = 0; // the real length: the last group may be short
            ListNode end = before;
            while (len < size && end.next != null) {
                end = end.next;
                len++;
            }
            if (len % 2 == 0) {
                ListNode first = before.next; // reverse the group's links
                ListNode after = end.next;
                ListNode prev = after;
                ListNode cur = first;
                while (cur != after) {
                    ListNode next = cur.next;
                    cur.next = prev;
                    prev = cur;
                    cur = next;
                }
                before.next = end; // the old last node now comes first
                before = first; // the old first node is now last
            } else {
                before = end;
            }
        }
        return head;
    }
}
