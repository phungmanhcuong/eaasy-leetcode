class Solution {
    public Node connect(Node root) {
        Node levelStart = root; // first node of a level that is already linked
        while (levelStart != null) {
            Node dummy = new Node(0); // placeholder in front of the next level's list
            Node tail = dummy;
            for (Node node = levelStart; node != null; node = node.next) {
                if (node.left != null) {
                    tail.next = node.left; // append each existing child to the next level's list
                    tail = tail.next;
                }
                if (node.right != null) {
                    tail.next = node.right;
                    tail = tail.next;
                }
            }
            levelStart = dummy.next; // the first child found, wherever it is
        }
        return root;
    }
}
