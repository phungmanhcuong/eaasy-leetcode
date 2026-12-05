class Solution {
    public String getSmallestString(String s) {
        char[] a = s.toCharArray();
        for (int i = 0; i + 1 < a.length; i++) {
            if ((a[i] - a[i + 1]) % 2 == 0 && a[i] > a[i + 1]) { // same parity, and swapping makes it smaller
                char t = a[i];
                a[i] = a[i + 1];
                a[i + 1] = t;
                break; // only one swap is allowed
            }
        }
        return new String(a);
    }
}
