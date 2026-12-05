class Solution {
    public int maxRemovals(String source, String pattern, int[] targetIndices) {
        int m = pattern.length();
        boolean[] target = new boolean[source.length()];
        for (int t : targetIndices) {
            target[t] = true;
        }
        int none = Integer.MIN_VALUE / 2;
        int[] best = new int[m + 1]; // best[j]: most removals while the first j pattern letters are matched
        Arrays.fill(best, none);
        best[0] = 0;
        for (int i = 0; i < source.length(); i++) {
            int gain = target[i] ? 1 : 0;
            for (int j = m; j >= 0; j--) { // high j first, so each letter is used once
                int skip = best[j] + gain; // this letter is not part of the pattern: remove it if allowed
                int use = j > 0 && source.charAt(i) == pattern.charAt(j - 1) ? best[j - 1] : none;
                best[j] = Math.max(skip, use);
            }
        }
        return best[m];
    }
}
