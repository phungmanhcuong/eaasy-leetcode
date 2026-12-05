class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode odd = head; // tail of the chain of nodes at positions 1, 3, 5, ...
        ListNode evenHead = head.next;
        ListNode even = evenHead; // tail of the chain of nodes at positions 2, 4, 6, ...
        while (even != null && even.next != null) {
            odd.next = even.next; // the node after an even one is odd
            odd = odd.next;
            even.next = odd.next; // the node after that is even (or null)
            even = even.next;
        }
        odd.next = evenHead; // the even chain follows the odd chain
        return head;
    }
}
