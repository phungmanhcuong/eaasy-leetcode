class Solution {
    public int minXor(int[] nums, int k) {
        int n = nums.length;
        int[] px = new int[n + 1]; // prefix XORs
        for (int i = 0; i < n; i++) {
            px[i + 1] = px[i] ^ nums[i];
        }
        final int inf = Integer.MAX_VALUE;
        int[] prev = new int[n + 1]; // one piece: the whole prefix
        for (int i = 0; i <= n; i++) {
            prev[i] = i == 0 ? inf : px[i];
        }
        for (int j = 2; j <= k; j++) {
            int[] cur = new int[n + 1];
            Arrays.fill(cur, inf);
            for (int i = j; i <= n; i++) {
                for (int t = j - 1; t < i; t++) { // the last piece is nums[t .. i-1]
                    if (prev[t] == inf) {
                        continue;
                    }
                    int worst = Math.max(prev[t], px[i] ^ px[t]);
                    cur[i] = Math.min(cur[i], worst);
                }
            }
            prev = cur;
        }
        return prev[n];
    }
}
