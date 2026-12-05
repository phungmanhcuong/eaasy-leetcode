class Solution {
    private int[] nums;
    private int n;

    public boolean circularArrayLoop(int[] nums) {
        this.nums = nums.clone();
        this.n = nums.length;
        for (int start = 0; start < n; start++) {
            if (this.nums[start] == 0) {
                continue; // known dead
            }
            boolean forward = this.nums[start] > 0;
            int slow = start;
            int fast = start;
            while (true) {
                slow = step(slow, forward);
                fast = step(fast, forward);
                if (fast != -1) {
                    fast = step(fast, forward);
                }
                if (slow == -1 || fast == -1) {
                    break; // the path changes direction or hits a self-loop: no valid cycle from here
                }
                if (slow == fast) {
                    return true;
                }
            }
            // every cell on this path leads nowhere: zero them so later starts stop at once
            int cur = start;
            while (this.nums[cur] != 0 && (this.nums[cur] > 0) == forward) {
                int next = ((cur + this.nums[cur]) % n + n) % n;
                this.nums[cur] = 0;
                cur = next;
            }
        }
        return false;
    }

    /** The next index, or -1 if the move is not allowed (other direction, dead cell, or a self-loop). */
    private int step(int i, boolean forward) {
        if (nums[i] == 0 || (nums[i] > 0) != forward) {
            return -1;
        }
        int next = ((i + nums[i]) % n + n) % n;
        return next == i ? -1 : next;
    }
}
