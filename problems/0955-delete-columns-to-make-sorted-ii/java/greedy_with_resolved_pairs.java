class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();
        boolean[] resolved = new boolean[n]; // resolved[i]: row i is already strictly before row i + 1
        int deletions = 0;
        for (int c = 0; c < m; c++) {
            boolean bad = false;
            for (int i = 0; i + 1 < n && !bad; i++) {
                bad = !resolved[i] && strs[i].charAt(c) > strs[i + 1].charAt(c); // breaks a pair that is still tied
            }
            if (bad) {
                deletions++; // this column has to go; nothing is learnt from it
                continue;
            }
            for (int i = 0; i + 1 < n; i++) {
                if (strs[i].charAt(c) < strs[i + 1].charAt(c)) {
                    resolved[i] = true; // later columns no longer matter for this pair
                }
            }
        }
        return deletions;
    }
}
