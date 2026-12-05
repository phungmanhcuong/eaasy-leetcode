class Solution {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode front = head;
        for (int i = 1; i < k; i++) {
            front = front.next; // the k-th node from the start
        }
        ListNode back = head;
        ListNode runner = front;
        while (runner.next != null) { // runner is k - 1 nodes ahead of back
            runner = runner.next;
            back = back.next; // ends on the k-th node from the end
        }
        int tmp = front.val;
        front.val = back.val;
        back.val = tmp;
        return head;
    }
}
