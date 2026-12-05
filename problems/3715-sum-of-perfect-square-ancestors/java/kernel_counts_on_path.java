class Solution {
    public long sumOfAncestors(int n, int[][] edges, int[] nums) {
        int maxV = 1;
        for (int x : nums) {
            maxV = Math.max(maxV, x);
        }
        int[] spf = new int[maxV + 1]; // smallest prime factor
        for (int i = 2; i <= maxV; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= maxV; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }
        int[] kernel = new int[n]; // square-free part: primes with an odd power
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            int k = 1;
            while (x > 1) {
                int p = spf[x];
                int e = 0;
                while (x % p == 0) {
                    x /= p;
                    e++;
                }
                if (e % 2 == 1) {
                    k *= p;
                }
            }
            kernel[i] = k;
        }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        Map<Integer, Integer> onPath = new HashMap<>(); // square-free parts of the ancestors
        long total = 0;
        Deque<int[]> stack = new ArrayDeque<>(); // {node, parent, leaving?}
        stack.push(new int[] {0, -1, 0});
        while (!stack.isEmpty()) {
            int[] f = stack.pop();
            int v = f[0];
            if (f[2] == 1) {
                onPath.merge(kernel[v], -1, Integer::sum); // leaving: v is no longer an ancestor
                continue;
            }
            total += onPath.getOrDefault(kernel[v], 0); // ancestors with the same part
            onPath.merge(kernel[v], 1, Integer::sum);
            stack.push(new int[] {v, f[1], 1});
            for (int u : adj.get(v)) {
                if (u != f[1]) {
                    stack.push(new int[] {u, v, 0});
                }
            }
        }
        return total;
    }
}
