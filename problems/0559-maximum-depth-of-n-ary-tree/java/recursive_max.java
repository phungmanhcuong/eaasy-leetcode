class Solution {
    public int maxDepth(Node root) {
        if (root == null) {
            return 0;
        }
        int deepest = 0;
        for (Node child : root.children) {
            deepest = Math.max(deepest, maxDepth(child));
        }
        return 1 + deepest; // this node plus the deepest subtree below it
    }
}
