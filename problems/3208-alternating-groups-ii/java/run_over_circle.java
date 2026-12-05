class Solution {
    public int numberOfAlternatingGroups(int[] colors, int k) {
        int n = colors.length;
        int count = 0;
        int run = 1; // alternating tiles ending at position i
        for (int i = 1; i < n + k - 1; i++) { // go past the end to catch groups that wrap
            run = colors[i % n] != colors[(i - 1) % n] ? run + 1 : 1;
            if (run >= k && i >= k - 1) { // the window ending here (one per start) alternates
                count++;
            }
        }
        return count;
    }
}
