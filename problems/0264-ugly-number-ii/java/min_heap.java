class Solution {
    public int nthUglyNumber(int n) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        Set<Long> seen = new HashSet<>();
        heap.add(1L);
        seen.add(1L);
        long cur = 1;
        for (int k = 0; k < n; k++) {
            cur = heap.poll(); // the k-th smallest ugly number (0-based)
            for (long f : new long[] {2, 3, 5}) {
                if (seen.add(cur * f)) { // long: candidates beyond the n-th can exceed the int range
                    heap.add(cur * f);
                }
            }
        }
        return (int) cur;
    }
}
