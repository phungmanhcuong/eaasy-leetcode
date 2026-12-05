class SnapshotArray {
    private final List<List<int[]>> history = new ArrayList<>(); // per index: {snap id, value}, snap ids increasing
    private int snapId = 0;

    public SnapshotArray(int length) {
        for (int i = 0; i < length; i++) {
            List<int[]> list = new ArrayList<>();
            list.add(new int[] {0, 0}); // the initial value
            history.add(list);
        }
    }

    public void set(int index, int val) {
        List<int[]> list = history.get(index);
        int[] last = list.get(list.size() - 1);
        if (last[0] == snapId) {
            last[1] = val; // changed again before the next snapshot: only the latest value counts
        } else {
            list.add(new int[] {snapId, val});
        }
    }

    public int snap() {
        return snapId++;
    }

    public int get(int index, int snap_id) {
        List<int[]> list = history.get(index);
        int lo = 0;
        int hi = list.size() - 1; // the last entry with snap id <= snap_id
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (list.get(mid)[0] <= snap_id) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return list.get(lo)[1];
    }
}
