class Solution {
    public int[] maximizeXor(int[] nums, int[][] queries) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> queries[a][1] - queries[b][1]); // smallest limit first
        int[][] child = new int[sorted.length * 31 + 1][2]; // bit trie; node 0 is the root, 0 = missing
        int nodes = 1;
        int[] res = new int[queries.length];
        int next = 0;
        for (int qi : order) {
            int x = queries[qi][0];
            int limit = queries[qi][1];
            while (next < sorted.length && sorted[next] <= limit) { // add every number allowed now
                int node = 0;
                for (int b = 29; b >= 0; b--) {
                    int bit = sorted[next] >> b & 1;
                    if (child[node][bit] == 0) {
                        child[node][bit] = nodes++;
                    }
                    node = child[node][bit];
                }
                next++;
            }
            if (next == 0) {
                res[qi] = -1; // no number is small enough
                continue;
            }
            int node = 0;
            int xor = 0;
            for (int b = 29; b >= 0; b--) {
                int want = (x >> b & 1) ^ 1; // the opposite bit makes this bit of the XOR 1
                if (child[node][want] != 0) {
                    xor |= 1 << b;
                    node = child[node][want];
                } else {
                    node = child[node][want ^ 1];
                }
            }
            res[qi] = xor;
        }
        return res;
    }
}
