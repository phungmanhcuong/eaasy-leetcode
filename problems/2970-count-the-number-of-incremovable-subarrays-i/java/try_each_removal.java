class Solution {
    public int incremovableSubarrayCount(int[] nums) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) { // remove nums[i..j]
                int prev = Integer.MIN_VALUE;
                boolean ok = true;
                for (int t = 0; t < n && ok; t++) {
                    if (t >= i && t <= j) {
                        continue;
                    }
                    ok = nums[t] > prev; // what is left must go strictly up
                    prev = nums[t];
                }
                if (ok) {
                    count++;
                }
            }
        }
        return count;
    }
}
