class Solution {
    public int sumDistance(int[] nums, String s, int d) {
        final long mod = 1_000_000_007;
        int n = nums.length;
        long[] pos = new long[n];
        for (int i = 0; i < n; i++) {
            pos[i] = nums[i] + (s.charAt(i) == 'R' ? (long) d : -(long) d); // bouncing = passing through
        }
        Arrays.sort(pos);
        long total = 0;
        long before = 0; // sum of the positions to the left
        for (int i = 0; i < n; i++) {
            total = (total + (pos[i] * i - before) % mod + mod) % mod; // distances to every robot on the left
            before += pos[i];
        }
        return (int) total;
    }
}
