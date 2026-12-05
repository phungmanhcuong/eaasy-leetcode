class Solution {
    private final Map<Long, Integer> memo = new HashMap<>();

    public int getKth(int lo, int hi, int k) {
        Integer[] nums = new Integer[hi - lo + 1];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = lo + i;
        }
        Arrays.sort(nums, (a, b) -> {
            int pa = power(a);
            int pb = power(b);
            return pa != pb ? pa - pb : a - b; // fewer steps first, then the smaller number
        });
        return nums[k - 1];
    }

    /** Steps to reach 1: halve even numbers, map odd x to 3x + 1. */
    private int power(long x) {
        if (x == 1) {
            return 0;
        }
        Integer cached = memo.get(x);
        if (cached != null) {
            return cached;
        }
        int steps = 1 + power(x % 2 == 0 ? x / 2 : 3 * x + 1);
        memo.put(x, steps);
        return steps;
    }
}
