class Solution {
    public List<Integer> postorder(Node root) {
        LinkedList<Integer> res = new LinkedList<>();
        if (root == null) {
            return res;
        }
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            res.addFirst(node.val); // building the list from the back reverses "node, children right-to-left"
            for (Node child : node.children) {
                stack.push(child); // in order: the last child is popped first
            }
        }
        return res;
    }
}
