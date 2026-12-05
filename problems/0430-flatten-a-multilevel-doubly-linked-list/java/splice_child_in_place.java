class Solution {
    public Node flatten(Node head) {
        for (Node node = head; node != null; node = node.next) {
            if (node.child == null) {
                continue;
            }
            Node child = node.child;
            Node tail = child;
            while (tail.next != null) {
                tail = tail.next; // last node of the child level (its own children are handled later)
            }
            tail.next = node.next; // the rest of this level follows the child level
            if (node.next != null) {
                node.next.prev = tail;
            }
            node.next = child; // the child level follows the node
            child.prev = node;
            node.child = null;
        }
        return head;
    }
}
