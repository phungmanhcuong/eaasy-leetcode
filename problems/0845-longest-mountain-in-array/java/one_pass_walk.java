class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        int best = 0;
        int i = 0;
        while (i + 1 < n) {
            int start = i;
            while (i + 1 < n && arr[i] < arr[i + 1]) {
                i++; // climb
            }
            int peak = i;
            while (i + 1 < n && arr[i] > arr[i + 1]) {
                i++; // descend
            }
            if (start < peak && peak < i) {
                best = Math.max(best, i - start + 1); // both a way up and a way down
            }
            if (i == start) {
                i++; // a flat step: nothing moved, skip it
            }
            // otherwise i is the foot of this mountain and may be the foot of the next one
        }
        return best;
    }
}
