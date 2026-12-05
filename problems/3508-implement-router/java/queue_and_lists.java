class Router {
    private final int limit;
    private final Deque<int[]> queue = new ArrayDeque<>(); // packets in arrival order
    private final Set<Long> present = new HashSet<>(); // catches duplicates
    private final Map<Integer, List<Integer>> times = new HashMap<>(); // destination -> timestamps
    private final Map<Integer, Integer> gone = new HashMap<>(); // how many of those already left

    public Router(int memoryLimit) {
        limit = memoryLimit;
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        long key = key(source, destination, timestamp);
        if (present.contains(key)) {
            return false;
        }
        if (queue.size() == limit) {
            forwardPacket(); // full: drop the oldest
        }
        queue.add(new int[] {source, destination, timestamp});
        present.add(key);
        times.computeIfAbsent(destination, z -> new ArrayList<>()).add(timestamp);
        return true;
    }

    public int[] forwardPacket() {
        if (queue.isEmpty()) {
            return new int[0];
        }
        int[] p = queue.poll();
        present.remove(key(p[0], p[1], p[2]));
        gone.merge(p[1], 1, Integer::sum); // the oldest packet of this destination left
        return p;
    }

    public int getCount(int destination, int startTime, int endTime) {
        List<Integer> list = times.get(destination);
        if (list == null) {
            return 0;
        }
        int from = gone.getOrDefault(destination, 0);
        return firstAbove(list, from, endTime) - firstAtLeast(list, from, startTime);
    }

    private long key(int s, int d, int t) {
        return ((long) s * 200_001 + d) * 1_000_000_001L + t;
    }

    private int firstAtLeast(List<Integer> a, int lo, int x) {
        int hi = a.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a.get(mid) < x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    private int firstAbove(List<Integer> a, int lo, int x) {
        int hi = a.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a.get(mid) <= x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
