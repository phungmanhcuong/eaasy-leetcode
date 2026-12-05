class Solution {
    public ListNode sortList(ListNode head) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }
        ListNode dummy = new ListNode(0, head);
        for (int width = 1; width < n; width *= 2) { // runs of this length are already sorted
            ListNode tail = dummy; // end of the part merged in this pass
            ListNode cur = dummy.next;
            while (cur != null) {
                ListNode a = cur;
                ListNode b = cut(a, width); // b starts the second run; a's run is cut off
                cur = cut(b, width); // the rest of the list, for the next pair
                // merge a and b behind tail
                while (a != null && b != null) {
                    if (a.val <= b.val) {
                        tail.next = a;
                        a = a.next;
                    } else {
                        tail.next = b;
                        b = b.next;
                    }
                    tail = tail.next;
                }
                tail.next = a != null ? a : b;
                while (tail.next != null) {
                    tail = tail.next;
                }
            }
        }
        return dummy.next;
    }

    /** Cuts the list after `width` nodes and returns the head of the remainder. */
    private ListNode cut(ListNode node, int width) {
        for (int i = 1; i < width && node != null; i++) {
            node = node.next;
        }
        if (node == null) {
            return null;
        }
        ListNode rest = node.next;
        node.next = null;
        return rest;
    }
}
