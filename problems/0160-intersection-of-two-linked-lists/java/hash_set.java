class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        Set<ListNode> inA = new HashSet<>();
        for (ListNode node = headA; node != null; node = node.next) {
            inA.add(node);
        }
        for (ListNode node = headB; node != null; node = node.next) {
            if (inA.contains(node)) {
                return node; // the first node of B that also belongs to A
            }
        }
        return null;
    }
}
