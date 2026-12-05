class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int[] parents = new int[n];
        for (int i = 0; i < n; i++) {
            for (int c : new int[] {leftChild[i], rightChild[i]}) {
                if (c != -1 && ++parents[c] > 1) {
                    return false; // a node with two parents
                }
            }
        }
        int root = -1;
        for (int i = 0; i < n; i++) {
            if (parents[i] == 0) {
                if (root != -1) {
                    return false; // two nodes without a parent
                }
                root = i;
            }
        }
        if (root == -1) {
            return false; // everyone has a parent: there is a cycle
        }
        int seen = 0; // count the nodes reachable from the root
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            seen++;
            if (leftChild[u] != -1) {
                stack.push(leftChild[u]);
            }
            if (rightChild[u] != -1) {
                stack.push(rightChild[u]);
            }
        }
        return seen == n; // otherwise some nodes sit on a separate cycle
    }
}
