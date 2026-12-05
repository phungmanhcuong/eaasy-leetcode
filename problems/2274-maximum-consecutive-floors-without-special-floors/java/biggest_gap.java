class Solution {
    public int maxConsecutive(int bottom, int top, int[] special) {
        int[] s = special.clone();
        Arrays.sort(s);
        int best = Math.max(s[0] - bottom, top - s[s.length - 1]); // below the first and above the last
        for (int i = 1; i < s.length; i++) {
            best = Math.max(best, s[i] - s[i - 1] - 1); // floors strictly between two special ones
        }
        return best;
    }
}
