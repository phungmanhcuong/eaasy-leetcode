class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int m = nums1.length;
        int n = nums2.length;
        int[] best = new int[k];
        // take i digits from nums1 and k - i from nums2
        for (int i = Math.max(0, k - n); i <= Math.min(k, m); i++) {
            int[] cand = merge(pick(nums1, i), pick(nums2, k - i));
            if (greater(cand, 0, best, 0)) {
                best = cand;
            }
        }
        return best;
    }

    /** The largest subsequence of length len (problem 402 / 1673, for the maximum). */
    private int[] pick(int[] nums, int len) {
        int[] stack = new int[len];
        int top = 0;
        int drop = nums.length - len; // how many digits may still be thrown away
        for (int x : nums) {
            while (top > 0 && stack[top - 1] < x && drop > 0) {
                top--;
                drop--;
            }
            if (top < len) {
                stack[top++] = x;
            } else {
                drop--; // no room: this digit is one of those thrown away
            }
        }
        return stack;
    }

    /** The largest interleaving: always take from the sequence whose remaining part is larger. */
    private int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        for (int r = 0; r < res.length; r++) {
            res[r] = greater(a, i, b, j) ? a[i++] : b[j++];
        }
        return res;
    }

    /** Is a[i..] larger than b[j..] in dictionary order (a longer sequence wins a tie)? */
    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        return j == b.length || (i < a.length && a[i] > b[j]);
    }
}
