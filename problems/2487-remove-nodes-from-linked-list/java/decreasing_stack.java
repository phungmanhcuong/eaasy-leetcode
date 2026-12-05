class Solution {
    public ListNode removeNodes(ListNode head) {
        Deque<ListNode> stack = new ArrayDeque<>(); // kept nodes, values never increasing
        for (ListNode cur = head; cur != null; cur = cur.next) {
            while (!stack.isEmpty() && stack.peek().val < cur.val) {
                stack.pop(); // a bigger value lies to its right: remove it
            }
            stack.push(cur);
        }
        ListNode next = null;
        while (!stack.isEmpty()) { // link the kept nodes, from the last one back
            ListNode v = stack.pop();
            v.next = next;
            next = v;
        }
        return next;
    }
}
