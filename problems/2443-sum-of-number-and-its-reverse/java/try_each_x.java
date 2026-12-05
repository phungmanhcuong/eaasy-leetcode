class Solution {
    public boolean sumOfNumberAndReverse(int num) {
        for (int x = 0; x <= num; x++) {
            int r = 0;
            for (int v = x; v > 0; v /= 10) {
                r = r * 10 + v % 10;
            }
            if (x + r == num) {
                return true;
            }
        }
        return false;
    }
}
