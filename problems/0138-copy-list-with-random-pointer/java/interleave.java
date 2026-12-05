class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        // 1. put each copy right after its original: A -> A' -> B -> B' -> ...
        for (Node node = head; node != null; node = node.next.next) {
            Node copy = new Node(node.val);
            copy.next = node.next;
            node.next = copy;
        }
        // 2. the copy of node.random is the node after node.random
        for (Node node = head; node != null; node = node.next.next) {
            if (node.random != null) {
                node.next.random = node.random.next;
            }
        }
        // 3. separate the two lists again, restoring the original
        Node copyHead = head.next;
        for (Node node = head; node != null; node = node.next) {
            Node copy = node.next;
            node.next = copy.next;
            copy.next = copy.next == null ? null : copy.next.next;
        }
        return copyHead;
    }
}
