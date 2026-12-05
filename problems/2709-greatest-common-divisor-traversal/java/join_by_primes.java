class Solution {
    private final Map<Integer, Integer> parent = new HashMap<>();

    public boolean canTraverseAllPairs(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return true;
        }
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (x == 1) {
                return false; // 1 shares no factor with anything
            }
            for (int p = 2; (long) p * p <= x; p++) {
                if (x % p == 0) {
                    union(i, n + p); // primes are extra nodes, numbered after the indexes
                    while (x % p == 0) {
                        x /= p;
                    }
                }
            }
            if (x > 1) {
                union(i, n + x);
            }
        }
        int root = find(0);
        for (int i = 1; i < n; i++) {
            if (find(i) != root) {
                return false;
            }
        }
        return true;
    }

    private int find(int x) {
        parent.putIfAbsent(x, x);
        int p = parent.get(x);
        if (p != x) {
            p = find(p);
            parent.put(x, p);
        }
        return p;
    }

    private void union(int a, int b) {
        parent.put(find(a), find(b));
    }
}
