class Solution {
    public long[] getDistances(int[] arr) {
        int n = arr.length;
        Map<Integer, List<Integer>> groups = new HashMap<>(); // value -> its indexes, in order
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
        long[] res = new long[n];
        for (List<Integer> idx : groups.values()) {
            long total = 0;
            for (int i : idx) {
                total += i;
            }
            long before = 0; // sum of the indexes to the left within the group
            for (int k = 0; k < idx.size(); k++) {
                long i = idx.get(k);
                long after = total - before - i; // sum of the indexes to the right
                int right = idx.size() - k - 1;
                res[(int) i] = (k * i - before) + (after - right * i);
                before += i;
            }
        }
        return res;
    }
}
