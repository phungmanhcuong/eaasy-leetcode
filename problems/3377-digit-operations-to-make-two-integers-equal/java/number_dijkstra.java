class Solution {
    public int minOperations(int n, int m) {
        int digits = String.valueOf(n).length();
        int limit = 1;
        for (int i = 0; i < digits; i++) {
            limit *= 10; // numbers stay below 10^digits
        }
        boolean[] composite = new boolean[limit];
        composite[0] = true;
        composite[1] = true; // 0 and 1 are not prime
        for (int i = 2; (long) i * i < limit; i++) {
            if (!composite[i]) {
                for (int j = i * i; j < limit; j += i) {
                    composite[j] = true;
                }
            }
        }
        if (!composite[n] || !composite[m]) {
            return -1; // n or m is prime
        }
        int[] best = new int[limit];
        Arrays.fill(best, Integer.MAX_VALUE);
        best[n] = n; // the starting value counts too
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        heap.add(new int[] {n, n});
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int v = cur[1];
            if (cur[0] > best[v]) {
                continue;
            }
            if (v == m) {
                return cur[0];
            }
            for (int p = 1; p < limit; p *= 10) { // each digit position
                int d = v / p % 10;
                for (int step : new int[] {-1, 1}) {
                    if ((step == -1 && d == 0) || (step == 1 && d == 9)) {
                        continue;
                    }
                    int u = v + step * p;
                    if (composite[u] && cur[0] + u < best[u]) { // never step onto a prime
                        best[u] = cur[0] + u;
                        heap.add(new int[] {best[u], u});
                    }
                }
            }
        }
        return -1;
    }
}
