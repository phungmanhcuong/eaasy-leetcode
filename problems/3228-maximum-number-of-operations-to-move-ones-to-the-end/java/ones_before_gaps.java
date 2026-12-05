class Solution {
    public int maxOperations(String s) {
        int ones = 0; // 1s seen so far
        int ops = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            } else if (i > 0 && s.charAt(i - 1) == '1') {
                ops += ones; // a new block of 0s: every 1 before it will jump over it once
            }
        }
        return ops;
    }
}
