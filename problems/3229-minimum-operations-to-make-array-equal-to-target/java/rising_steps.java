class Solution {
    public long minimumOperations(int[] nums, int[] target) {
        long ops = 0;
        long prev = 0; // the difference at the previous index
        for (int i = 0; i < nums.length; i++) {
            long d = (long) target[i] - nums[i];
            if (d > 0 && prev > 0) {
                ops += Math.max(0, d - prev); // ranges going up can continue; only the extra is new
            } else if (d < 0 && prev < 0) {
                ops += Math.max(0, prev - d); // the same for ranges going down
            } else {
                ops += Math.abs(d); // the sign changed: all new ranges
            }
            prev = d;
        }
        return ops;
    }
}
