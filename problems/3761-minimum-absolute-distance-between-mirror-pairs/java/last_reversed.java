class Solution {
    public int minMirrorPairDistance(int[] nums) {
        Map<Integer, Integer> latest = new HashMap<>(); // reverse(nums[i]) -> latest i
        int best = Integer.MAX_VALUE;
        for (int j = 0; j < nums.length; j++) {
            Integer i = latest.get(nums[j]);
            if (i != null) {
                best = Math.min(best, j - i); // an earlier number whose reverse is nums[j]
            }
            latest.put(reverse(nums[j]), j);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    private int reverse(int x) {
        int r = 0;
        for (; x > 0; x /= 10) {
            r = r * 10 + x % 10; // leading zeros of the reverse disappear
        }
        return r;
    }
}
