class Solution {
    public int minDifference(int[] nums) {
        int n = nums.length;
        int base = 0; // differences between known neighbours cannot change
        int lo = Integer.MAX_VALUE;
        int hi = Integer.MIN_VALUE; // smallest and biggest number next to a gap
        for (int i = 0; i < n; i++) {
            if (nums[i] == -1) {
                continue;
            }
            if (i + 1 < n && nums[i + 1] != -1) {
                base = Math.max(base, Math.abs(nums[i] - nums[i + 1]));
            }
            if ((i > 0 && nums[i - 1] == -1) || (i + 1 < n && nums[i + 1] == -1)) {
                lo = Math.min(lo, nums[i]);
                hi = Math.max(hi, nums[i]);
            }
        }
        if (lo == Integer.MAX_VALUE) {
            return base; // no gap next to a known number
        }
        int left = base;
        int right = hi - lo;
        while (left < right) {
            int mid = (left + right) / 2;
            if (works(nums, mid, (long) lo + mid, (long) hi - mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private boolean works(int[] nums, int d, long x, long y) {
        int n = nums.length;
        int i = 0;
        while (i < n) {
            if (nums[i] != -1) {
                i++;
                continue;
            }
            int j = i;
            while (j < n && nums[j] == -1) {
                j++;
            }
            long a = i > 0 ? nums[i - 1] : -1; // known neighbours (-1 = none)
            long b = j < n ? nums[j] : -1;
            boolean ok = fits(x, a, b, d) || fits(y, a, b, d); // one value for the whole gap
            if (!ok && j - i >= 2 && y - x <= d) { // start with one value, switch to the other
                ok = (near(x, a, d) && near(y, b, d)) || (near(y, a, d) && near(x, b, d));
            }
            if (!ok) {
                return false;
            }
            i = j;
        }
        return true;
    }

    private boolean fits(long v, long a, long b, int d) {
        return near(v, a, d) && near(v, b, d);
    }

    private boolean near(long v, long a, int d) {
        return a == -1 || Math.abs(v - a) <= d; // no neighbour: nothing to check
    }
}
