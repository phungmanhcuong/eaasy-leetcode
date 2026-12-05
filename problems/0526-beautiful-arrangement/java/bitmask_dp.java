class Solution {
    public int countArrangement(int n) {
        int[] ways = new int[1 << n]; // ways[mask]: arrangements of the numbers in mask on the first |mask| positions
        ways[0] = 1;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (ways[mask] == 0) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1; // the next position to fill
            for (int x = 1; x <= n; x++) {
                int bit = 1 << (x - 1);
                if ((mask & bit) == 0 && (x % pos == 0 || pos % x == 0)) {
                    ways[mask | bit] += ways[mask];
                }
            }
        }
        return ways[(1 << n) - 1];
    }
}
