class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        int[] seenBy = new int[n]; // 0: untouched; otherwise the (1-based) start whose walk visited the cell
        for (int start = 0; start < n; start++) {
            if (seenBy[start] != 0) {
                continue; // already explored from an earlier start: nothing new can be found
            }
            int tag = start + 1;
            int cur = start;
            boolean forward = nums[start] > 0;
            while (seenBy[cur] == 0 && (nums[cur] > 0) == forward) {
                seenBy[cur] = tag;
                int next = ((cur + nums[cur]) % n + n) % n;
                if (next == cur) {
                    break; // a cycle of length 1 does not count
                }
                cur = next;
            }
            // the walk returned to a cell of this same walk, still in the same direction, and not by a self-loop
            if (seenBy[cur] == tag && (nums[cur] > 0) == forward
                    && ((cur + nums[cur]) % n + n) % n != cur) {
                return true;
            }
        }
        return false;
    }
}
