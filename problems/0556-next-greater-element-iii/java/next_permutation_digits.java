class Solution {
    public int nextGreaterElement(int n) {
        char[] d = Integer.toString(n).toCharArray();
        int i = d.length - 2;
        while (i >= 0 && d[i] >= d[i + 1]) {
            i--; // the suffix behind i is non-increasing: it is already the largest arrangement of its digits
        }
        if (i < 0) {
            return -1; // all digits non-increasing: no larger arrangement exists
        }
        int j = d.length - 1;
        while (d[j] <= d[i]) {
            j--; // the smallest digit of the suffix that is larger than d[i]
        }
        char t = d[i];
        d[i] = d[j];
        d[j] = t;
        for (int lo = i + 1, hi = d.length - 1; lo < hi; lo++, hi--) { // make the suffix as small as possible
            t = d[lo];
            d[lo] = d[hi];
            d[hi] = t;
        }
        long value = Long.parseLong(new String(d));
        return value > Integer.MAX_VALUE ? -1 : (int) value;
    }
}
