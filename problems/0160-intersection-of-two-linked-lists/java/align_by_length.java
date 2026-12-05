class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int lenA = length(headA);
        int lenB = length(headB);
        ListNode a = headA;
        ListNode b = headB;
        for (; lenA > lenB; lenA--) {
            a = a.next; // skip the surplus of the longer list
        }
        for (; lenB > lenA; lenB--) {
            b = b.next;
        }
        while (a != b) { // both are now equally far from the end
            a = a.next;
            b = b.next;
        }
        return a;
    }

    private int length(ListNode node) {
        int n = 0;
        for (; node != null; node = node.next) {
            n++;
        }
        return n;
    }
}
