class Solution {
    public String getSmallestString(String s, int k) {
        char[] a = s.toCharArray();
        for (int i = 0; i < a.length && k > 0; i++) {
            int c = a[i] - 'a';
            int toA = Math.min(c, 26 - c); // steps to 'a', going down or wrapping up past 'z'
            if (toA <= k) {
                a[i] = 'a';
                k -= toA;
            } else {
                a[i] = (char) (a[i] - k); // as low as the budget allows
                k = 0;
            }
        }
        return new String(a);
    }
}
