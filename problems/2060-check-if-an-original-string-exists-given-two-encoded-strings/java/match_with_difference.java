class Solution {
    private String s1;
    private String s2;
    private final Map<Long, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        return can(0, 0, 0);
    }

    /** diff > 0: s1 has diff wildcard letters not yet matched; diff < 0: s2 has -diff. */
    private boolean can(int i, int j, int diff) {
        long key = ((long) i * 41 + j) * 100_000L + diff + 50_000;
        Boolean known = memo.get(key);
        if (known != null) {
            return known;
        }
        boolean res = false;
        int n1 = s1.length();
        int n2 = s2.length();
        if (i == n1 && j == n2) {
            res = diff == 0;
        } else if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int value = 0; // take the next 1, 2 or 3 digits as one number
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)) && !res; k++) {
                value = value * 10 + (s1.charAt(k) - '0');
                res = can(k + 1, j, diff + value);
            }
        } else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int value = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)) && !res; k++) {
                value = value * 10 + (s2.charAt(k) - '0');
                res = can(i, k + 1, diff - value);
            }
        } else if (diff > 0) {
            res = j < n2 && can(i, j + 1, diff - 1); // a wildcard of s1 matches s2's letter
        } else if (diff < 0) {
            res = i < n1 && can(i + 1, j, diff + 1); // a wildcard of s2 matches s1's letter
        } else {
            res = i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j) && can(i + 1, j + 1, 0);
        }
        memo.put(key, res);
        return res;
    }
}
