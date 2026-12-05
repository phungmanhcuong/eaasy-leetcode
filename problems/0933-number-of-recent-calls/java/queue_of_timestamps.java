class RecentCounter {
    private final Deque<Integer> window = new ArrayDeque<>();

    public RecentCounter() {
    }

    public int ping(int t) {
        window.add(t);
        while (window.peek() < t - 3000) {
            window.poll(); // too old now, and for every later call as well
        }
        return window.size();
    }
}
