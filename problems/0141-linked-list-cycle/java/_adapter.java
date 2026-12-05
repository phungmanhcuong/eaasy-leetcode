class Adapter {
    /** args: [values, pos]. Builds the list, links the tail to the node at index pos (-1: no cycle). */
    static Object run(List<Object> args) {
        List<?> values = (List<?>) args.get(0);
        int pos = (Integer) args.get(1);
        ListNode head = null;
        ListNode tail = null;
        ListNode entry = null;
        int i = 0;
        for (Object v : values) {
            ListNode node = new ListNode((Integer) v);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
            if (i++ == pos) {
                entry = node;
            }
        }
        if (entry != null) {
            tail.next = entry;
        }
        return new Solution().hasCycle(head);
    }
}
