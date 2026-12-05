class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Deque<Integer> s1 = new ArrayDeque<>();
        Deque<Integer> s2 = new ArrayDeque<>();
        for (ListNode n = l1; n != null; n = n.next) {
            s1.push(n.val);
        }
        for (ListNode n = l2; n != null; n = n.next) {
            s2.push(n.val);
        }
        ListNode head = null; // the result grows towards the front
        int carry = 0;
        while (!s1.isEmpty() || !s2.isEmpty() || carry > 0) {
            int sum = carry;
            if (!s1.isEmpty()) {
                sum += s1.pop(); // the tops are the lowest digits not yet added
            }
            if (!s2.isEmpty()) {
                sum += s2.pop();
            }
            ListNode node = new ListNode(sum % 10);
            node.next = head; // put the new digit in front of the digits computed so far
            head = node;
            carry = sum / 10;
        }
        return head;
    }
}
