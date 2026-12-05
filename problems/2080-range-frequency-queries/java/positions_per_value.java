class RangeFreqQuery {
    private final Map<Integer, List<Integer>> positions = new HashMap<>(); // value -> its indexes, in order

    public RangeFreqQuery(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            positions.computeIfAbsent(arr[i], key -> new ArrayList<>()).add(i);
        }
    }

    public int query(int left, int right, int value) {
        List<Integer> p = positions.get(value);
        if (p == null) {
            return 0;
        }
        return firstAtLeast(p, right + 1) - firstAtLeast(p, left); // indexes in [left, right]
    }

    private int firstAtLeast(List<Integer> p, int x) {
        int lo = 0;
        int hi = p.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (p.get(mid) < x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
