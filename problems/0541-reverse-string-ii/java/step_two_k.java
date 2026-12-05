class Solution {
    public String reverseStr(String s, int k) {
        char[] a = s.toCharArray();
        for (int start = 0; start < a.length; start += 2 * k) {
            int lo = start;
            int hi = Math.min(start + k - 1, a.length - 1); // fewer than k left: reverse what is there
            while (lo < hi) {
                char t = a[lo];
                a[lo++] = a[hi];
                a[hi--] = t;
            }
        }
        return new String(a);
    }
}
