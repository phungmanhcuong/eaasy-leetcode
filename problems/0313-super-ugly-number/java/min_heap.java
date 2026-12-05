class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        long[] ugly = new long[n];
        ugly[0] = 1;
        // entries {candidate value, prime, index into ugly}: candidate = ugly[index] * prime
        PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        for (int p : primes) {
            heap.add(new long[] {p, p, 0});
        }
        for (int i = 1; i < n; i++) {
            ugly[i] = heap.peek()[0];
            while (heap.peek()[0] == ugly[i]) { // pop every entry with this value (duplicates across primes)
                long[] e = heap.poll();
                int idx = (int) e[2] + 1;
                heap.add(new long[] {ugly[idx] * e[1], e[1], idx}); // that prime's next candidate
            }
        }
        return (int) ugly[n - 1];
    }
}
