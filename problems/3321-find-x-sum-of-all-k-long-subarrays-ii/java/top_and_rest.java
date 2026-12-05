class Solution {
    private final TreeSet<Long> top = new TreeSet<>(); // the x best (count, value) pairs
    private final TreeSet<Long> rest = new TreeSet<>(); // everything else in the window
    private long topSum = 0; // sum of count * value over the top set
    private int x;

    public long[] findXSum(int[] nums, int k, int x) {
        this.x = x;
        int n = nums.length;
        Map<Integer, Integer> count = new HashMap<>();
        long[] res = new long[n - k + 1];
        for (int i = 0; i < n; i++) {
            change(count, nums[i], 1); // enters the window
            if (i >= k) {
                change(count, nums[i - k], -1); // leaves the window
            }
            if (i >= k - 1) {
                res[i - k + 1] = topSum;
            }
        }
        return res;
    }

    private long key(long c, long v) {
        return c << 31 | v; // sorts by count, then by value (values are below 2^31)
    }

    private void change(Map<Integer, Integer> count, int v, int d) {
        int old = count.getOrDefault(v, 0);
        if (old > 0) {
            long k = key(old, v);
            if (top.remove(k)) {
                topSum -= (long) old * v;
            } else {
                rest.remove(k);
            }
        }
        int now = old + d;
        count.put(v, now);
        if (now > 0) {
            rest.add(key(now, v));
        }
        while (top.size() < x && !rest.isEmpty()) { // fill the top set
            moveUp(rest.pollLast());
        }
        while (!rest.isEmpty() && !top.isEmpty() && rest.last() > top.first()) { // a better pair is waiting
            long out = top.pollFirst();
            topSum -= (out >> 31) * (out & Integer.MAX_VALUE);
            moveUp(rest.pollLast());
            rest.add(out);
        }
    }

    private void moveUp(long kk) {
        top.add(kk);
        topSum += (kk >> 31) * (kk & Integer.MAX_VALUE);
    }
}
