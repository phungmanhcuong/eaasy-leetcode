class Solution {
    public Node connect(Node root) {
        Node leftmost = root; // first node of the level whose children are being linked
        while (leftmost != null && leftmost.left != null) {
            for (Node node = leftmost; node != null; node = node.next) { // walk the finished level like a list
                node.left.next = node.right; // the two children of one parent
                if (node.next != null) {
                    node.right.next = node.next.left; // across the gap to the next parent's child
                }
            }
            leftmost = leftmost.left;
        }
        return root;
    }
}
