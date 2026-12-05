class Solution {
    public boolean[] canEat(int[] candiesCount, int[][] queries) {
        int n = candiesCount.length;
        long[] before = new long[n + 1]; // candies of all types before type i
        for (int i = 0; i < n; i++) {
            before[i + 1] = before[i] + candiesCount[i];
        }
        boolean[] res = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int type = queries[q][0];
            long day = queries[q][1];
            long cap = queries[q][2];
            long fewest = day + 1; // eating at least one candy every day
            long most = (day + 1) * cap; // eating as many as allowed every day
            // candies of `type` are candy numbers before[type] + 1 .. before[type + 1] in eating order
            res[q] = fewest <= before[type + 1] && most > before[type];
        }
        return res;
    }
}
