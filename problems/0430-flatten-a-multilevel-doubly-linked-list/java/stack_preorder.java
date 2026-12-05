class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(head);
        Node prev = null;
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            if (prev != null) {
                prev.next = node;
                node.prev = prev;
            }
            if (node.next != null) {
                stack.push(node.next); // comes after everything below the child
            }
            if (node.child != null) {
                stack.push(node.child); // popped first: the child level comes directly behind the node
                node.child = null;
            }
            prev = node;
        }
        return head;
    }
}
