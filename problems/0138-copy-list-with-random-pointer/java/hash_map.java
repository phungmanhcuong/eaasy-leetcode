class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> copyOf = new HashMap<>(); // original node -> its copy
        for (Node node = head; node != null; node = node.next) {
            copyOf.put(node, new Node(node.val)); // pass 1: create every copy
        }
        for (Node node = head; node != null; node = node.next) {
            Node copy = copyOf.get(node); // pass 2: translate both pointers through the map
            copy.next = copyOf.get(node.next); // get(null) is null: the end of the list
            copy.random = copyOf.get(node.random);
        }
        return copyOf.get(head);
    }
}
