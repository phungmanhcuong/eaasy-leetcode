class Solution {
    public boolean canTransform(String start, String result) {
        int n = start.length();
        int i = 0;
        int j = 0;
        while (true) {
            while (i < n && start.charAt(i) == 'X') {
                i++; // next piece of start
            }
            while (j < n && result.charAt(j) == 'X') {
                j++; // next piece of result
            }
            if (i == n || j == n) {
                return i == n && j == n; // both must run out of pieces together
            }
            char piece = start.charAt(i);
            if (piece != result.charAt(j)) {
                return false; // the order of the pieces never changes
            }
            if (piece == 'L' && i < j) {
                return false; // L can only move left
            }
            if (piece == 'R' && i > j) {
                return false; // R can only move right
            }
            i++;
            j++;
        }
    }
}
