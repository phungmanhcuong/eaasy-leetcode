class Solution {
    private final List<Integer> res = new ArrayList<>();

    public List<Integer> postorder(Node root) {
        if (root != null) {
            for (Node child : root.children) {
                postorder(child); // every subtree first, left to right
            }
            res.add(root.val); // then the node
        }
        return res;
    }
}
