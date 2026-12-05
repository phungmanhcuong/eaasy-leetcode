class Solution {
    public void deleteNode(ListNode node) {
        node.val = node.next.val; // this node takes over its successor's value ...
        node.next = node.next.next; // ... and the successor is removed instead
    }
}
