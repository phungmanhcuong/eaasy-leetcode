class Solution {
    private int fromEnd = 0;

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }
        head.next = removeNthFromEnd(head.next, n);
        fromEnd++; // on the way back: this node is the fromEnd-th from the end
        return fromEnd == n ? head.next : head;
    }
}
