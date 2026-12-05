class Solution {
    public long[] distance(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> groups = new HashMap<>(); // value -> its indexes, in order
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        long[] res = new long[n];
        for (List<Integer> idx : groups.values()) {
            long total = 0;
            for (int i : idx) {
                total += i;
            }
            long before = 0; // sum of the indexes to the left in this group
            for (int k = 0; k < idx.size(); k++) {
                long i = idx.get(k);
                long after = total - before - i;
                res[(int) i] = (k * i - before) + (after - (idx.size() - 1 - k) * i);
                before += i;
            }
        }
        return res;
    }
}
