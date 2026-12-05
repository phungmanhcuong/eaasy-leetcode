class Solution {
    public int minimumSeconds(List<Integer> nums) {
        int n = nums.size();
        Map<Integer, Integer> first = new HashMap<>(); // first index of each value
        Map<Integer, Integer> last = new HashMap<>(); // latest index seen of each value
        Map<Integer, Integer> gap = new HashMap<>(); // biggest distance between neighbouring copies
        for (int i = 0; i < n; i++) {
            int v = nums.get(i);
            if (last.containsKey(v)) {
                gap.merge(v, i - last.get(v), Math::max);
            } else {
                first.put(v, i);
                gap.put(v, 0);
            }
            last.put(v, i);
        }
        int best = Integer.MAX_VALUE;
        for (int v : gap.keySet()) {
            int wrap = first.get(v) + n - last.get(v); // the gap around the end of the circle
            best = Math.min(best, Math.max(gap.get(v), wrap) / 2); // it fills from both sides
        }
        return best;
    }
}
