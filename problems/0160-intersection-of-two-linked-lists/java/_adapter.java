class Adapter {
    /**
     * args: [onlyA, onlyB, shared]: the values before the junction in each list, and the shared tail.
     * Returns the index of the returned node within list A, or -1 for null.
     */
    static Object run(List<Object> args) {
        ListNode shared = build((List<?>) args.get(2), null);
        ListNode headA = build((List<?>) args.get(0), shared);
        ListNode headB = build((List<?>) args.get(1), shared);
        ListNode res = new Solution().getIntersectionNode(headA, headB);
        int i = 0;
        for (ListNode node = headA; node != null; node = node.next, i++) {
            if (node == res) {
                return i;
            }
        }
        return res == null ? -1 : -2; // -2: a node that is not in list A
    }

    private static ListNode build(List<?> values, ListNode tail) {
        ListNode head = tail;
        for (int i = values.size() - 1; i >= 0; i--) {
            head = new ListNode((Integer) values.get(i), head);
        }
        return head;
    }
}
