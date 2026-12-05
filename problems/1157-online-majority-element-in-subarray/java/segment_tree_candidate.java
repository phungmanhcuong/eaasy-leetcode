class MajorityChecker {
    private final int n;
    private final int[] candidate; // per tree node: the Boyer-Moore candidate of its range
    private final int[] surplus; // and by how much it outnumbers the rest after pairwise cancellation
    private final Map<Integer, List<Integer>> positions = new HashMap<>(); // value -> sorted indices
    private int queryCandidate;
    private int querySurplus;

    public MajorityChecker(int[] arr) {
        n = arr.length;
        candidate = new int[4 * n];
        surplus = new int[4 * n];
        for (int i = 0; i < n; i++) {
            positions.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
        build(1, 0, n - 1, arr);
    }

    private void build(int node, int lo, int hi, int[] arr) {
        if (lo == hi) {
            candidate[node] = arr[lo];
            surplus[node] = 1;
            return;
        }
        int mid = (lo + hi) / 2;
        build(2 * node, lo, mid, arr);
        build(2 * node + 1, mid + 1, hi, arr);
        // merge two summaries: equal candidates add up, different ones cancel
        if (candidate[2 * node] == candidate[2 * node + 1]) {
            candidate[node] = candidate[2 * node];
            surplus[node] = surplus[2 * node] + surplus[2 * node + 1];
        } else if (surplus[2 * node] >= surplus[2 * node + 1]) {
            candidate[node] = candidate[2 * node];
            surplus[node] = surplus[2 * node] - surplus[2 * node + 1];
        } else {
            candidate[node] = candidate[2 * node + 1];
            surplus[node] = surplus[2 * node + 1] - surplus[2 * node];
        }
    }

    public int query(int left, int right, int threshold) {
        queryCandidate = 0;
        querySurplus = 0;
        collect(1, 0, n - 1, left, right);
        List<Integer> where = positions.get(queryCandidate);
        if (where == null) {
            return -1;
        }
        int count = firstAbove(where, right) - firstAbove(where, left - 1); // occurrences inside [left, right]
        return count >= threshold ? queryCandidate : -1;
    }

    private void collect(int node, int lo, int hi, int left, int right) {
        if (right < lo || hi < left) {
            return;
        }
        if (left <= lo && hi <= right) {
            if (candidate[node] == queryCandidate) {
                querySurplus += surplus[node];
            } else if (querySurplus >= surplus[node]) {
                querySurplus -= surplus[node];
            } else {
                queryCandidate = candidate[node];
                querySurplus = surplus[node] - querySurplus;
            }
            return;
        }
        int mid = (lo + hi) / 2;
        collect(2 * node, lo, mid, left, right);
        collect(2 * node + 1, mid + 1, hi, left, right);
    }

    /** Number of entries of the sorted list that are <= limit. */
    private int firstAbove(List<Integer> list, int limit) {
        int lo = 0;
        int hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (list.get(mid) <= limit) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
