class Solution {
    private static final int BITS = 20; // numbers are below 2^20
    private int[][] child;
    private int[] count; // how many window numbers pass through each trie node
    private int used = 1;

    public int maximumStrongPairXor(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        child = new int[a.length * (BITS + 1) + 1][2];
        count = new int[a.length * (BITS + 1) + 1];
        int best = 0;
        int left = 0;
        for (int y : a) { // y is the larger number of the pair
            change(y, 1);
            while (2 * a[left] < y) { // too small to pair with y (or anything after it)
                change(a[left], -1);
                left++;
            }
            best = Math.max(best, bestXor(y));
        }
        return best;
    }

    private void change(int x, int delta) {
        int node = 0;
        for (int b = BITS - 1; b >= 0; b--) {
            int bit = x >> b & 1;
            if (child[node][bit] == 0) {
                child[node][bit] = used++;
            }
            node = child[node][bit];
            count[node] += delta;
        }
    }

    private int bestXor(int y) {
        int node = 0;
        int result = 0;
        for (int b = BITS - 1; b >= 0; b--) {
            int want = (y >> b & 1) ^ 1; // the opposite bit gives a 1 in the XOR
            if (child[node][want] != 0 && count[child[node][want]] > 0) {
                result |= 1 << b;
                node = child[node][want];
            } else {
                node = child[node][want ^ 1];
            }
        }
        return result;
    }
}
