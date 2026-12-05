class Solution {
    public int minimumPartition(String s, int k) {
        int pieces = 1;
        long value = 0; // the current piece's value
        for (char c : s.toCharArray()) {
            int d = c - '0';
            if (d > k) {
                return -1; // even a single digit is too big
            }
            if (value * 10 + d > k) {
                pieces++; // this digit starts a new piece
                value = d;
            } else {
                value = value * 10 + d;
            }
        }
        return pieces;
    }
}
