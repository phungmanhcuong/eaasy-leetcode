class Solution {
    public int findMaximumXOR(int[] nums) {
        int[][] child = new int[nums.length * 31 + 1][2]; // trie nodes; 0 means "no child" (node 0 is the root)
        int nodes = 1;
        int best = 0;
        for (int x : nums) {
            int node = 0;
            for (int bit = 30; bit >= 0; bit--) { // insert x, highest bit first
                int b = x >> bit & 1;
                if (child[node][b] == 0) {
                    child[node][b] = nodes++;
                }
                node = child[node][b];
            }
            // the best partner for x among the numbers inserted so far (x itself included)
            node = 0;
            int value = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int b = x >> bit & 1;
                if (child[node][1 - b] != 0) {
                    value |= 1 << bit; // a number with the opposite bit exists: this bit of the XOR is 1
                    node = child[node][1 - b];
                } else {
                    node = child[node][b];
                }
            }
            best = Math.max(best, value);
        }
        return best;
    }
}
