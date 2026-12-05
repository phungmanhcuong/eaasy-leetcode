class Solution {
    public int findMinDifference(List<String> timePoints) {
        int n = timePoints.size();
        int[] minutes = new int[n];
        for (int i = 0; i < n; i++) {
            String t = timePoints.get(i);
            minutes[i] = Integer.parseInt(t.substring(0, 2)) * 60 + Integer.parseInt(t.substring(3));
        }
        Arrays.sort(minutes);
        int best = minutes[0] + 1440 - minutes[n - 1]; // from the last time, past midnight, to the first
        for (int i = 1; i < n; i++) {
            best = Math.min(best, minutes[i] - minutes[i - 1]);
        }
        return best;
    }
}
