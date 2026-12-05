class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        if (sum % 2 != 0) {
            return false; // two equal halves need an even total
        }
        int target = sum / 2;
        boolean[] reachable = new boolean[target + 1]; // reachable[t]: some subset of the numbers seen sums to t
        reachable[0] = true;
        for (int x : nums) {
            for (int t = target; t >= x; t--) { // downwards: each number is used at most once
                if (reachable[t - x]) {
                    reachable[t] = true;
                }
            }
            if (reachable[target]) {
                return true;
            }
        }
        return false;
    }
}
