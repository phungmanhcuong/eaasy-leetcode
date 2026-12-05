class Solution {
    public int minKBitFlips(int[] nums, int k) {
        Deque<Integer> starts = new ArrayDeque<>(); // start indices of the flips that still cover index i
        int flips = 0;
        for (int i = 0; i < nums.length; i++) {
            if (!starts.isEmpty() && starts.peekFirst() + k <= i) {
                starts.pollFirst(); // expired
            }
            if ((nums[i] + starts.size()) % 2 == 0) { // currently 0
                if (i + k > nums.length) {
                    return -1;
                }
                starts.addLast(i);
                flips++;
            }
        }
        return flips;
    }
}
