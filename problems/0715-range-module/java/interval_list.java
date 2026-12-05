class RangeModule {
    private List<int[]> ranges = new ArrayList<>(); // disjoint, non-touching, sorted half-open ranges [start, end)

    public RangeModule() {
    }

    public void addRange(int left, int right) {
        List<int[]> next = new ArrayList<>();
        boolean placed = false;
        for (int[] r : ranges) {
            if (r[1] < left) {
                next.add(r); // entirely before, not even touching
            } else if (r[0] > right) {
                if (!placed) {
                    next.add(new int[] {left, right});
                    placed = true;
                }
                next.add(r);
            } else {
                left = Math.min(left, r[0]); // overlaps or touches: absorb it
                right = Math.max(right, r[1]);
            }
        }
        if (!placed) {
            next.add(new int[] {left, right});
        }
        ranges = next;
    }

    public boolean queryRange(int left, int right) {
        for (int[] r : ranges) {
            if (r[0] <= left && right <= r[1]) {
                return true; // ranges never touch, so one of them must contain the whole query
            }
        }
        return false;
    }

    public void removeRange(int left, int right) {
        List<int[]> next = new ArrayList<>();
        for (int[] r : ranges) {
            if (r[1] <= left || r[0] >= right) {
                next.add(r); // untouched
                continue;
            }
            if (r[0] < left) {
                next.add(new int[] {r[0], left}); // the part that sticks out on the left survives
            }
            if (r[1] > right) {
                next.add(new int[] {right, r[1]});
            }
        }
        ranges = next;
    }
}
