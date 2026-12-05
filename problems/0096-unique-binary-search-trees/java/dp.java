class Solution {
    public int numTrees(int n) {
        int[] count = new int[n + 1]; // count[k]: search trees with k keys
        count[0] = 1; // the empty tree
        for (int k = 1; k <= n; k++) {
            for (int left = 0; left < k; left++) {
                // the root is the (left + 1)-th smallest key: `left` keys go left, k - 1 - left go right
                count[k] += count[left] * count[k - 1 - left];
            }
        }
        return count[n];
    }
}
