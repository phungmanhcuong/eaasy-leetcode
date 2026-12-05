class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
        int[] bits = new int[31]; // how many numbers in the window have each bit
        int best = Integer.MAX_VALUE;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            change(bits, nums[right], 1);
            while (left <= right && orOf(bits) >= k) {
                best = Math.min(best, right - left + 1);
                change(bits, nums[left], -1); // try a shorter window
                left++;
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    private void change(int[] bits, int x, int d) {
        for (int b = 0; b < 31; b++) {
            if ((x >> b & 1) == 1) {
                bits[b] += d;
            }
        }
    }

    private int orOf(int[] bits) {
        int or = 0;
        for (int b = 0; b < 31; b++) {
            if (bits[b] > 0) {
                or |= 1 << b;
            }
        }
        return or;
    }
}
