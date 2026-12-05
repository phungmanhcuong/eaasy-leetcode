class Solution {
    private static final int BITS = 15; // values are below 2^15
    private int[][] child;
    private int[] count;
    private int nodes;

    public int countPairs(int[] nums, int low, int high) {
        return pairsBelow(nums, high + 1) - pairsBelow(nums, low);
    }

    /** Pairs i < j with nums[i] ^ nums[j] < limit. */
    private int pairsBelow(int[] nums, int limit) {
        child = new int[nums.length * (BITS + 1) + 1][2];
        count = new int[nums.length * (BITS + 1) + 1]; // how many numbers pass through each trie node
        nodes = 1;
        int pairs = 0;
        for (int x : nums) {
            int node = 0;
            for (int b = BITS - 1; b >= 0 && node != -1; b--) {
                int xb = x >> b & 1;
                if ((limit >> b & 1) == 1) {
                    // numbers with the same bit here make this XOR bit 0 < 1: all of them count
                    int same = child[node][xb];
                    if (same != 0) {
                        pairs += count[same];
                    }
                    node = child[node][xb ^ 1] == 0 ? -1 : child[node][xb ^ 1]; // XOR bit 1: still equal so far
                } else {
                    node = child[node][xb] == 0 ? -1 : child[node][xb]; // XOR bit must be 0 to stay below
                }
            }
            insert(x);
        }
        return pairs;
    }

    private void insert(int x) {
        int node = 0;
        for (int b = BITS - 1; b >= 0; b--) {
            int bit = x >> b & 1;
            if (child[node][bit] == 0) {
                child[node][bit] = nodes++;
            }
            node = child[node][bit];
            count[node]++;
        }
    }
}
