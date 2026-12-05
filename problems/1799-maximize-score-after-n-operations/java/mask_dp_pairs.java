class Solution {
    public int maxScore(int[] nums) {
        int m = nums.length;
        int[][] g = new int[m][m]; // gcd of every pair, computed once
        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < m; j++) {
                g[i][j] = gcd(nums[i], nums[j]);
            }
        }
        int[] best = new int[1 << m]; // best[used]: highest score after pairing the numbers in `used`
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int used = 0; used < (1 << m); used++) {
            if (best[used] < 0) {
                continue;
            }
            int op = Integer.bitCount(used) / 2 + 1; // the number of the next operation
            for (int i = 0; i < m; i++) {
                if ((used >> i & 1) == 1) {
                    continue;
                }
                for (int j = i + 1; j < m; j++) {
                    if ((used >> j & 1) == 0) {
                        int next = used | (1 << i) | (1 << j);
                        best[next] = Math.max(best[next], best[used] + op * g[i][j]);
                    }
                }
            }
        }
        return best[(1 << m) - 1];
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
