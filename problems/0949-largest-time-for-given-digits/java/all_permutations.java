class Solution {
    public String largestTimeFromDigits(int[] arr) {
        int best = -1; // minutes since midnight
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 4; k++) {
                    if (i == j || i == k || j == k) {
                        continue;
                    }
                    int l = 6 - i - j - k; // the remaining index
                    int hours = arr[i] * 10 + arr[j];
                    int minutes = arr[k] * 10 + arr[l];
                    if (hours < 24 && minutes < 60) {
                        best = Math.max(best, hours * 60 + minutes);
                    }
                }
            }
        }
        return best < 0 ? "" : String.format("%02d:%02d", best / 60, best % 60);
    }
}
