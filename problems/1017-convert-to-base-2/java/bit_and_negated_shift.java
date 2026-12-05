class Solution {
    public String baseNeg2(int n) {
        if (n == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (n != 0) {
            sb.append(n & 1); // the lowest digit is the parity, as in base 2
            n = -(n >> 1); // (n - digit) / -2
        }
        return sb.reverse().toString();
    }
}
