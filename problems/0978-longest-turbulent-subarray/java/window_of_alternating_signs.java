class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int n = arr.length;
        int best = 1;
        int start = 0; // first index of the current turbulent window
        for (int i = 1; i < n; i++) {
            int sign = Integer.compare(arr[i], arr[i - 1]);
            if (sign == 0) {
                start = i; // nothing containing this pair is turbulent
            } else if (i >= 2 && Integer.compare(arr[i - 1], arr[i - 2]) == sign) {
                start = i - 1; // same direction twice: only the last pair can be kept
            }
            best = Math.max(best, i - start + 1);
        }
        return best;
    }
}
