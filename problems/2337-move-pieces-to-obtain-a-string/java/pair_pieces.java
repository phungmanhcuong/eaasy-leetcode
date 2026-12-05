class Solution {
    public boolean canChange(String start, String target) {
        int n = start.length();
        int i = 0;
        int j = 0;
        while (true) {
            while (i < n && start.charAt(i) == '_') {
                i++;
            }
            while (j < n && target.charAt(j) == '_') {
                j++;
            }
            if (i == n || j == n) {
                return i == n && j == n; // both must run out of pieces together
            }
            char c = start.charAt(i);
            if (c != target.charAt(j)) {
                return false; // pieces cannot pass each other, so the order must match
            }
            if (c == 'L' && i < j) {
                return false; // L can only move left
            }
            if (c == 'R' && i > j) {
                return false; // R can only move right
            }
            i++;
            j++;
        }
    }
}
