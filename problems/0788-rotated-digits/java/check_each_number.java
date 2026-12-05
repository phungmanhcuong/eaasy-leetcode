class Solution {
    public int rotatedDigits(int n) {
        int count = 0;
        for (int x = 1; x <= n; x++) {
            boolean changes = false; // some digit turns into a different digit
            boolean valid = true;
            for (int rest = x; rest > 0 && valid; rest /= 10) {
                int d = rest % 10;
                if (d == 3 || d == 4 || d == 7) {
                    valid = false; // these have no rotated form
                } else if (d == 2 || d == 5 || d == 6 || d == 9) {
                    changes = true;
                }
            }
            if (valid && changes) {
                count++;
            }
        }
        return count;
    }
}
