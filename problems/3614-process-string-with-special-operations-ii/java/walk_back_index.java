class Solution {
    public char processStr(String s, long k) {
        int n = s.length();
        long[] len = new long[n + 1]; // len[i]: result length after the first i steps
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '*') {
                len[i + 1] = Math.max(0, len[i] - 1);
            } else if (c == '#') {
                len[i + 1] = len[i] * 2;
            } else if (c == '%') {
                len[i + 1] = len[i];
            } else {
                len[i + 1] = len[i] + 1;
            }
        }
        if (k >= len[n]) {
            return '.';
        }
        for (int i = n - 1; i >= 0; i--) { // undo the steps one by one
            char c = s.charAt(i);
            if (c == '#') {
                if (k >= len[i]) {
                    k -= len[i]; // the copy matches the first half
                }
            } else if (c == '%') {
                k = len[i] - 1 - k; // mirror the position
            } else if (c != '*') {
                if (k == len[i]) {
                    return c; // this step added exactly that letter
                }
            } // '*' only shortened the end, which we are not looking at
        }
        return '.';
    }
}
