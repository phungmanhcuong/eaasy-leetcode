class Solution {
    public int findMinDifference(List<String> timePoints) {
        if (timePoints.size() > 1440) {
            return 0; // more times than minutes in a day: two of them are equal
        }
        boolean[] seen = new boolean[1440];
        for (String t : timePoints) {
            int m = Integer.parseInt(t.substring(0, 2)) * 60 + Integer.parseInt(t.substring(3));
            if (seen[m]) {
                return 0; // the same time twice
            }
            seen[m] = true;
        }
        int best = 1440;
        int first = -1;
        int prev = -1;
        for (int m = 0; m < 1440; m++) {
            if (!seen[m]) {
                continue;
            }
            if (prev >= 0) {
                best = Math.min(best, m - prev);
            } else {
                first = m;
            }
            prev = m;
        }
        return Math.min(best, first + 1440 - prev); // the pair across midnight
    }
}
