class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        int moved = 0;
        for (int start = 0; moved < n; start++) {
            // follow one cycle: start -> start + k -> start + 2k -> ... back to start
            int pos = start;
            int carried = nums[start];
            do {
                int next = (pos + k) % n;
                int tmp = nums[next];
                nums[next] = carried;
                carried = tmp;
                pos = next;
                moved++;
            } while (pos != start);
        }
    }
}
