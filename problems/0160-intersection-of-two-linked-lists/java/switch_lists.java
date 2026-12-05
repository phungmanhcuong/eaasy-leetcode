class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;
        while (a != b) {
            a = a == null ? headB : a.next; // at the end of A, continue at the head of B
            b = b == null ? headA : b.next; // at the end of B, continue at the head of A
        }
        return a; // the junction, or null when both ran off the end together
    }
}
