class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        for (int i = n - 2; i >= 0; i--) {
            int j = i + 1; // candidate for the first warmer day
            while (temperatures[j] <= temperatures[i] && res[j] > 0) {
                j += res[j]; // not warm enough: skip to the first day warmer than j
            }
            if (temperatures[j] > temperatures[i]) {
                res[i] = j - i;
            } // otherwise no warmer day exists: res[i] stays 0
        }
        return res;
    }
}
