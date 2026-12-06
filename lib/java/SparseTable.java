/** Range minimum on a fixed array: O(n log n) setup, O(1) per query. */
final class SparseTable {
    private final int[][] table; // table[j][i] = min of nums[i .. i + 2^j - 1]

    SparseTable(int[] nums) {
        int n = nums.length;
        int levels = 32 - Integer.numberOfLeadingZeros(n);
        table = new int[levels][];
        table[0] = nums.clone();
        for (int j = 1; j < levels; j++) {
            int half = 1 << (j - 1);
            table[j] = new int[n - (1 << j) + 1];
            for (int i = 0; i < table[j].length; i++) {
                table[j][i] = Math.min(table[j - 1][i], table[j - 1][i + half]);
            }
        }
    }

    int query(int l, int r) { // inclusive
        int j = 31 - Integer.numberOfLeadingZeros(r - l + 1);
        return Math.min(table[j][l], table[j][r - (1 << j) + 1]); // two blocks that cover [l, r]
    }
}
