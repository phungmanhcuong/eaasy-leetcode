class Solution {
    public int threeSumMulti(int[] arr, int target) {
        final long mod = 1_000_000_007;
        long[] count = new long[101];
        for (int x : arr) {
            count[x]++;
        }
        long total = 0;
        for (int x = 0; x <= 100; x++) {
            for (int y = x; y <= 100; y++) {
                int z = target - x - y;
                if (z < y || z > 100) {
                    continue; // keep x <= y <= z so that every value triple is seen once
                }
                long cx = count[x];
                long cy = count[y];
                long cz = count[z];
                if (x == y && y == z) {
                    total += cx * (cx - 1) * (cx - 2) / 6; // three out of the same value
                } else if (x == y) {
                    total += cx * (cx - 1) / 2 * cz; // two out of x, one z
                } else if (y == z) {
                    total += cx * (cy * (cy - 1) / 2); // one x, two out of y
                } else {
                    total += cx * cy * cz;
                }
                total %= mod;
            }
        }
        return (int) total;
    }
}
