class Solution {
    public int minJumps(int[] nums) {
        int n = nums.length;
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
        Map<Integer, List<Integer>> byFactor = new HashMap<>(); // prime -> indexes it divides
        for (int i = 0; i < n; i++) {
            for (int x = nums[i]; x > 1; ) {
                int p = spf[x];
                byFactor.computeIfAbsent(p, z -> new ArrayList<>()).add(i);
                while (x % p == 0) {
                    x /= p;
                }
            }
        }
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        dist[0] = 0;
        Set<Integer> used = new HashSet<>(); // primes whose teleport was already used
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        while (!queue.isEmpty()) {
            int i = queue.poll();
            if (i == n - 1) {
                return dist[i];
            }
            List<Integer> next = new ArrayList<>(List.of(i - 1, i + 1));
            int v = nums[i];
            if (v > 1 && spf[v] == v && used.add(v)) { // a prime, used for the first time
                next.addAll(byFactor.getOrDefault(v, List.of()));
            }
            for (int j : next) {
                if (j >= 0 && j < n && dist[j] == -1) {
                    dist[j] = dist[i] + 1;
                    queue.add(j);
                }
            }
        }
        return -1;
    }
}
