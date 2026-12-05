class Solution {
    public void reorderList(ListNode head) {
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            nodes.add(node);
        }
        int lo = 0;
        int hi = nodes.size() - 1;
        while (lo < hi) {
            nodes.get(lo).next = nodes.get(hi); // front -> back
            lo++;
            if (lo == hi) {
                break;
            }
            nodes.get(hi).next = nodes.get(lo); // back -> next front
            hi--;
        }
        nodes.get(lo).next = null; // the node where the two indices met is the new tail
    }
}
