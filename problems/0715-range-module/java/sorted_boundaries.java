class RangeModule {
    // sorted boundaries: even positions open a tracked range, odd positions close it
    private final List<Integer> bounds = new ArrayList<>();

    public RangeModule() {
    }

    /** First position whose value is >= x. */
    private int lower(int x) {
        int lo = 0;
        int hi = bounds.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (bounds.get(mid) < x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    /** First position whose value is > x. */
    private int upper(int x) {
        return lower(x + 1);
    }

    private void splice(int i, int j, boolean keepLeft, int left, boolean keepRight, int right) {
        bounds.subList(i, j).clear(); // drop every boundary between the two positions
        if (keepRight) {
            bounds.add(i, right);
        }
        if (keepLeft) {
            bounds.add(i, left);
        }
    }

    public void addRange(int left, int right) {
        int i = lower(left);
        int j = upper(right);
        // an even position means "outside a range here": the new boundary is needed
        splice(i, j, i % 2 == 0, left, j % 2 == 0, right);
    }

    public boolean queryRange(int left, int right) {
        int i = upper(left);
        int j = lower(right);
        return i == j && i % 2 == 1; // no boundary strictly inside, and we are inside a range
    }

    public void removeRange(int left, int right) {
        int i = lower(left);
        int j = upper(right);
        // an odd position means "inside a range here": the cut needs a boundary
        splice(i, j, i % 2 == 1, left, j % 2 == 1, right);
    }
}
