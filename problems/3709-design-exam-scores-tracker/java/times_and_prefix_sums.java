class ExamTracker {
    private final List<Integer> times = new ArrayList<>(); // increasing, as recorded
    private final List<Long> totals = new ArrayList<>(); // totals[i]: sum of the first i scores

    public ExamTracker() {
        totals.add(0L);
    }

    public void record(int time, int score) {
        times.add(time);
        totals.add(totals.get(totals.size() - 1) + score);
    }

    public long totalScore(int startTime, int endTime) {
        return totals.get(countUpTo(endTime)) - totals.get(countUpTo(startTime - 1));
    }

    private int countUpTo(int t) { // how many records have time <= t
        int lo = 0;
        int hi = times.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (times.get(mid) <= t) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
