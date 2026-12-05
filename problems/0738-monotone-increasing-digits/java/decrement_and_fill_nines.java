class Solution {
    public int monotoneIncreasingDigits(int n) {
        char[] d = Integer.toString(n).toCharArray();
        int nines = d.length; // every position from here on becomes 9
        for (int i = d.length - 1; i > 0; i--) {
            if (d[i - 1] > d[i]) {
                d[i - 1]--; // borrow: the left digit goes down by one ...
                nines = i; // ... and everything to its right can be as large as possible
            }
        }
        for (int i = nines; i < d.length; i++) {
            d[i] = '9';
        }
        return Integer.parseInt(new String(d));
    }
}
