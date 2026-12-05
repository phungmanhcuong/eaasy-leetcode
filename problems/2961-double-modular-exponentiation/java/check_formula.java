class Solution {
    public List<Integer> getGoodIndices(int[][] variables, int target) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < variables.length; i++) {
            int[] v = variables[i];
            long first = pow(v[0], v[1], 10); // a^b mod 10
            if (pow(first, v[2], v[3]) == target) { // (that)^c mod m
                res.add(i);
            }
        }
        return res;
    }

    private long pow(long base, long exp, long mod) {
        long r = 1 % mod;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                r = r * base % mod;
            }
            base = base * base % mod;
            exp >>= 1;
        }
        return r;
    }
}
