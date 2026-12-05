class TimeMap {
    private final Map<String, List<Integer>> times = new HashMap<>(); // increasing timestamps per key
    private final Map<String, List<String>> values = new HashMap<>(); // the value stored at each of them

    public TimeMap() {
    }

    public void set(String key, String value, int timestamp) {
        times.computeIfAbsent(key, k -> new ArrayList<>()).add(timestamp);
        values.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    public String get(String key, int timestamp) {
        List<Integer> ts = times.get(key);
        if (ts == null) {
            return "";
        }
        int lo = 0;
        int hi = ts.size(); // first index whose timestamp is larger than the query
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (ts.get(mid) <= timestamp) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo == 0 ? "" : values.get(key).get(lo - 1);
    }
}
