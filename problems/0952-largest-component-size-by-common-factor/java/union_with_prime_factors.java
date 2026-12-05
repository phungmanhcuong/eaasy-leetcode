class Solution {
    private int[] parent;

    public int largestComponentSize(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        parent = new int[max + 1]; // nodes are the integers themselves: numbers and primes share the id space
        for (int i = 0; i <= max; i++) {
            parent[i] = i;
        }
        for (int x : nums) {
            int rest = x;
            for (int p = 2; p * p <= rest; p++) {
                if (rest % p == 0) {
                    union(x, p); // x hangs on each of its prime factors
                    while (rest % p == 0) {
                        rest /= p;
                    }
                }
            }
            if (rest > 1) {
                union(x, rest); // the remaining prime factor
            }
        }
        Map<Integer, Integer> size = new HashMap<>();
        int best = 0;
        for (int x : nums) {
            best = Math.max(best, size.merge(find(x), 1, Integer::sum));
        }
        return best;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
