class Solution {
    private final List<Integer> res = new ArrayList<>();

    public List<Integer> preorder(Node root) {
        if (root != null) {
            res.add(root.val); // the node first
            for (Node child : root.children) {
                preorder(child); // then every subtree, left to right
            }
        }
        return res;
    }
}
