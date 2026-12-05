class Solution {
    public int minimumArrayLength(int[] nums) {
        int m = Integer.MAX_VALUE;
        for (int x : nums) {
            m = Math.min(m, x);
        }
        int copies = 0;
        for (int x : nums) {
            if (x % m != 0) {
                return 1; // x % m is a new, smaller value that wipes out everything else
            }
            if (x == m) {
                copies++;
            }
        }
        return (copies + 1) / 2; // copies of m can only cancel in pairs
    }
}
