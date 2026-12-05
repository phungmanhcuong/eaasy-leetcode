class Solution {
    public int maximumGap(String skill, String station) {
        int n = skill.length();
        int m = station.length();
        int[] early = new int[n]; // station of worker i when everyone is placed as early as possible
        for (int i = 0, j = 0; i < n; i++, j++) {
            while (station.charAt(j) != skill.charAt(i)) {
                j++;
            }
            early[i] = j;
        }
        int[] late = new int[n]; // ... as late as possible
        for (int i = n - 1, j = m - 1; i >= 0; i--, j--) {
            while (station.charAt(j) != skill.charAt(i)) {
                j--;
            }
            late[i] = j;
        }
        int best = 0;
        for (int i = 1; i < n; i++) {
            best = Math.max(best, late[i] - early[i - 1]); // early before the gap, late after it
        }
        return best;
    }
}
