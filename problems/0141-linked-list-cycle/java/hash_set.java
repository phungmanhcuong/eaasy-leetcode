class Solution {
    public boolean hasCycle(ListNode head) {
        Set<ListNode> seen = new HashSet<>(); // nodes are compared by identity, not by value
        for (ListNode node = head; node != null; node = node.next) {
            if (!seen.add(node)) {
                return true; // this node was visited before
            }
        }
        return false;
    }
}
