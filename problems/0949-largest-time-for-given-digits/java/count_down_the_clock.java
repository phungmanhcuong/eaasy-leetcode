class Solution {
    public String largestTimeFromDigits(int[] arr) {
        int[] want = new int[10];
        for (int d : arr) {
            want[d]++;
        }
        for (int t = 23 * 60 + 59; t >= 0; t--) {
            int h = t / 60;
            int m = t % 60;
            int[] have = new int[10];
            have[h / 10]++;
            have[h % 10]++;
            have[m / 10]++;
            have[m % 10]++;
            if (Arrays.equals(have, want)) {
                return String.format("%02d:%02d", h, m); // the first match from the top is the latest time
            }
        }
        return "";
    }
}
