class Solution {
    public String getSmallestString(int n, int k) {
        char[] s = new char[n];
        Arrays.fill(s, 'a'); // every letter is worth at least 1
        int extra = k - n; // value still to add
        for (int i = n - 1; i >= 0 && extra > 0; i--) { // the back letters can be big without hurting the order
            int add = Math.min(25, extra);
            s[i] = (char) ('a' + add);
            extra -= add;
        }
        return new String(s);
    }
}
