class MyCalendarThree {
    private static final int MAX = 1_000_000_000;
    // nodes are created only where bookings reach; ids follow the heap numbering and need 64 bits
    private final Map<Long, Integer> best = new HashMap<>(); // maximum count inside the node's range
    private final Map<Long, Integer> added = new HashMap<>(); // +1s that cover the whole node (never pushed down)

    public MyCalendarThree() {
    }

    public int book(int startTime, int endTime) {
        add(1L, 0, MAX, startTime, endTime - 1); // the event covers the unit slots start .. end - 1
        return best.get(1L);
    }

    private void add(long node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) {
            return;
        }
        if (l <= lo && hi <= r) {
            best.merge(node, 1, Integer::sum);
            added.merge(node, 1, Integer::sum);
            return;
        }
        int mid = lo + (hi - lo) / 2;
        add(2 * node, lo, mid, l, r);
        add(2 * node + 1, mid + 1, hi, l, r);
        int below = Math.max(best.getOrDefault(2 * node, 0), best.getOrDefault(2 * node + 1, 0));
        best.put(node, added.getOrDefault(node, 0) + below);
    }
}
