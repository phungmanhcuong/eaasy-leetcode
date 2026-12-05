class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int x : nums) {
            values.add(x);
        }
        int best = 0;
        for (int x : values) {
            if (x != Integer.MIN_VALUE && values.contains(x - 1)) { // the guard keeps x - 1 from wrapping around
                continue; // x is inside a run; the run is counted from its first value only
            }
            int end = x;
            while (end != Integer.MAX_VALUE && values.contains(end + 1)) {
                end++;
            }
            best = Math.max(best, end - x + 1);
        }
        return best;
    }
}
