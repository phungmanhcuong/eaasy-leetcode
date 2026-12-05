class Solution {
    public int[] productQueries(int n, int[][] queries) {
        final long mod = 1_000_000_007;
        List<Integer> exps = new ArrayList<>(); // the 1-bits of n, smallest first
        for (int b = 0; b < 31; b++) {
            if ((n >> b & 1) == 1) {
                exps.add(b);
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int total = 0;
            for (int i = queries[q][0]; i <= queries[q][1]; i++) {
                total += exps.get(i); // 2^a * 2^b = 2^(a + b)
            }
            long p = 1;
            for (int i = 0; i < total; i++) {
                p = p * 2 % mod;
            }
            res[q] = (int) p;
        }
        return res;
    }
}
