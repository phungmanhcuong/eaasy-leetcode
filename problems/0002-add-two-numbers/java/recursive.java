class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return add(l1, l2, 0);
    }

    private ListNode add(ListNode a, ListNode b, int carry) {
        if (a == null && b == null && carry == 0) {
            return null;
        }
        int sum = carry + (a != null ? a.val : 0) + (b != null ? b.val : 0);
        ListNode node = new ListNode(sum % 10);
        node.next = add(a != null ? a.next : null, b != null ? b.next : null, sum / 10);
        return node;
    }
}
