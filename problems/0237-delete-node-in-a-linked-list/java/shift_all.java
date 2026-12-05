class Solution {
    public void deleteNode(ListNode node) {
        while (node.next.next != null) {
            node.val = node.next.val; // pull each later value one node forward
            node = node.next;
        }
        node.val = node.next.val;
        node.next = null; // the last node is the one that disappears
    }
}
