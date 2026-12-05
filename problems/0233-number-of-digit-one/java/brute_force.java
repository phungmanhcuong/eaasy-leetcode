class Solution {
    public int countDigitOne(int n) {
        int count = 0;
        for (int x = 1; x <= n; x++) {
            for (int y = x; y > 0; y /= 10) {
                if (y % 10 == 1) {
                    count++;
                }
            }
        }
        return count;
    }
}
