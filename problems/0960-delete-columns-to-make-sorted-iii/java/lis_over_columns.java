class Solution {
    public int minDeletionSize(String[] strs) {
        int m = strs[0].length();
        int[] longest = new int[m]; // longest[j]: most columns that can be kept with column j as the last one
        int best = 0;
        for (int j = 0; j < m; j++) {
            longest[j] = 1;
            for (int i = 0; i < j; i++) {
                if (longest[i] + 1 > longest[j] && canFollow(strs, i, j)) {
                    longest[j] = longest[i] + 1;
                }
            }
            best = Math.max(best, longest[j]);
        }
        return m - best;
    }

    /** Column j may come directly after column i iff no row decreases from i to j. */
    private boolean canFollow(String[] strs, int i, int j) {
        for (String row : strs) {
            if (row.charAt(i) > row.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}
