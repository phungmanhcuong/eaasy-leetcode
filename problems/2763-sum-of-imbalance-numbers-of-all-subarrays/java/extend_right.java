class Solution {
    public int sumImbalanceNumbers(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int i = 0; i < n; i++) {
            boolean[] has = new boolean[n + 2]; // values are 1..n
            has[nums[i]] = true;
            int gaps = 0; // the imbalance of nums[i..j]
            for (int j = i + 1; j < n; j++) {
                int x = nums[j];
                if (!has[x]) {
                    gaps += 1 - (has[x - 1] ? 1 : 0) - (has[x + 1] ? 1 : 0); // a new value opens or closes gaps
                    has[x] = true;
                }
                total += gaps;
            }
        }
        return total;
    }
}
