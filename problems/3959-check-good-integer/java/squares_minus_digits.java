class Solution {
    public boolean checkGoodInteger(int n) {
        int diff = 0;
        for (; n > 0; n /= 10) {
            int d = n % 10;
            diff += d * d - d; // square sum minus digit sum, one digit at a time
        }
        return diff >= 50;
    }
}
