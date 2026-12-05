class Solution {
    public int punishmentNumber(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            if (canSplit(String.valueOf(i * i), 0, i)) {
                total += i * i;
            }
        }
        return total;
    }

    /** Can s[pos..] be cut into pieces that add up to `left`? */
    private boolean canSplit(String s, int pos, int left) {
        if (pos == s.length()) {
            return left == 0;
        }
        int value = 0;
        for (int end = pos; end < s.length(); end++) {
            value = value * 10 + (s.charAt(end) - '0');
            if (value > left) {
                break; // pieces only grow: stop early
            }
            if (canSplit(s, end + 1, left - value)) {
                return true;
            }
        }
        return false;
    }
}
