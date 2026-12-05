class Solution {
    public long splitArray(int[] nums) {
        int n = nums.length;
        boolean[] composite = new boolean[Math.max(2, n)];
        composite[0] = true;
        composite[1] = true; // 0 and 1 are not prime
        for (int i = 2; (long) i * i < n; i++) {
            if (!composite[i]) {
                for (int j = i * i; j < n; j += i) {
                    composite[j] = true;
                }
            }
        }
        long diff = 0;
        for (int i = 0; i < n; i++) {
            diff += composite[i] ? -nums[i] : nums[i]; // prime index: group A, else group B
        }
        return Math.abs(diff);
    }
}
