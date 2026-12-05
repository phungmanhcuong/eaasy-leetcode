class Solution {
    public int minSubarray(int[] nums, int p) {
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        int need = (int) (total % p); // the removed part must have this remainder
        if (need == 0) {
            return 0;
        }
        Map<Integer, Integer> last = new HashMap<>(); // prefix remainder -> the latest index it appeared
        last.put(0, -1);
        int prefix = 0;
        int best = nums.length;
        for (int i = 0; i < nums.length; i++) {
            prefix = (int) ((prefix + (long) nums[i]) % p);
            int want = ((prefix - need) % p + p) % p; // an earlier prefix with this remainder
            Integer j = last.get(want);
            if (j != null) {
                best = Math.min(best, i - j); // remove nums[j+1..i]
            }
            last.put(prefix, i);
        }
        return best == nums.length ? -1 : best; // removing everything is not allowed
    }
}
