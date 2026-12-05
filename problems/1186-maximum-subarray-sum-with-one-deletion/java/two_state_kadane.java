class Solution {
    public int maximumSum(int[] arr) {
        int keep = arr[0]; // best sum of a subarray ending here, nothing deleted
        int deleted = Integer.MIN_VALUE / 2; // best sum ending here with exactly one element deleted (non-empty)
        int best = arr[0];
        for (int i = 1; i < arr.length; i++) {
            int x = arr[i];
            // either the deletion happened earlier and x is appended, or x itself is the deleted element
            deleted = Math.max(deleted + x, keep);
            keep = Math.max(keep + x, x);
            best = Math.max(best, Math.max(keep, deleted));
        }
        return best;
    }
}
