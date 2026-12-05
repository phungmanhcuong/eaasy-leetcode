class Adapter {
    /** args: [list values, value of the node to delete]. Calls deleteNode on that node; returns the list. */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        int target = (Integer) args.get(1);
        ListNode head = null;
        ListNode tail = null;
        ListNode node = null;
        for (Object v : vals) {
            ListNode n = new ListNode((Integer) v);
            if (head == null) {
                head = n;
            } else {
                tail.next = n;
            }
            tail = n;
            if (n.val == target) {
                node = n;
            }
        }
        new Solution().deleteNode(node);
        List<Object> out = new ArrayList<>();
        for (ListNode n = head; n != null; n = n.next) {
            out.add(n.val);
        }
        return out;
    }
}
