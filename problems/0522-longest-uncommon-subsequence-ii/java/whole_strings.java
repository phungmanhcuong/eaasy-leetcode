class Solution {
    public int findLUSlength(String[] strs) {
        int best = -1;
        for (int i = 0; i < strs.length; i++) {
            boolean uncommon = true;
            for (int j = 0; j < strs.length && uncommon; j++) {
                if (i != j && isSubsequence(strs[i], strs[j])) {
                    uncommon = false; // strs[i] also occurs inside another string (equal strings included)
                }
            }
            if (uncommon) {
                best = Math.max(best, strs[i].length());
            }
        }
        return best;
    }

    /** Is a a subsequence of b? (problem 392) */
    private boolean isSubsequence(String a, String b) {
        if (a.length() > b.length()) {
            return false;
        }
        int i = 0;
        for (int j = 0; j < b.length() && i < a.length(); j++) {
            if (a.charAt(i) == b.charAt(j)) {
                i++;
            }
        }
        return i == a.length();
    }
}
