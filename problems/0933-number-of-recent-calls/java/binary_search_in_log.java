class RecentCounter {
    private final List<Integer> times = new ArrayList<>();

    public RecentCounter() {
    }

    public int ping(int t) {
        times.add(t);
        int lo = 0;
        int hi = times.size() - 1; // first index with times[i] >= t - 3000
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (times.get(mid) < t - 3000) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return times.size() - lo;
    }
}
