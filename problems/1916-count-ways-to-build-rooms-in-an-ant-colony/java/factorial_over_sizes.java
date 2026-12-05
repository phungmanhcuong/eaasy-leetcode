class Solution {
    private static final long MOD = 1_000_000_007;

    public int waysToBuildRooms(int[] prevRoom) {
        int n = prevRoom.length;
        int[] size = new int[n];
        int[] childCount = new int[n];
        for (int i = 1; i < n; i++) {
            childCount[prevRoom[i]]++;
        }
        Deque<Integer> leaves = new ArrayDeque<>(); // rooms whose children are all counted
        for (int i = 0; i < n; i++) {
            size[i] = 1;
            if (childCount[i] == 0) {
                leaves.add(i);
            }
        }
        while (!leaves.isEmpty()) { // children before parents, without recursion
            int v = leaves.poll();
            if (v != 0) {
                int p = prevRoom[v];
                size[p] += size[v];
                if (--childCount[p] == 0) {
                    leaves.add(p);
                }
            }
        }
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact = fact * i % MOD;
        }
        long sizeProduct = 1;
        for (int s : size) {
            sizeProduct = sizeProduct * s % MOD;
        }
        return (int) (fact * power(sizeProduct, MOD - 2) % MOD); // n! / (product of subtree sizes)
    }

    private long power(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = result * base % MOD;
            }
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }
}
