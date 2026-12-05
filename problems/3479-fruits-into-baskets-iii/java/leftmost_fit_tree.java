class Solution {
    private int[] tree;
    private int size;

    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = baskets.length;
        size = 1;
        while (size < n) {
            size *= 2;
        }
        tree = new int[2 * size]; // tree[node]: largest capacity in its range (0 = used or missing)
        for (int i = 0; i < n; i++) {
            tree[size + i] = baskets[i];
        }
        for (int i = size - 1; i >= 1; i--) {
            tree[i] = Math.max(tree[2 * i], tree[2 * i + 1]);
        }
        int unplaced = 0;
        for (int f : fruits) {
            if (tree[1] < f) {
                unplaced++; // no basket is big enough
                continue;
            }
            int node = 1;
            while (node < size) {
                node = tree[2 * node] >= f ? 2 * node : 2 * node + 1; // prefer the left half
            }
            tree[node] = 0; // this basket is now used
            for (node /= 2; node >= 1; node /= 2) {
                tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
            }
        }
        return unplaced;
    }
}
