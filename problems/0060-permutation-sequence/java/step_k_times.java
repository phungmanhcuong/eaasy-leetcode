class Solution {
    public String getPermutation(int n, int k) {
        char[] p = new char[n];
        for (int i = 0; i < n; i++) {
            p[i] = (char) ('1' + i);
        }
        for (int step = 1; step < k; step++) {
            // next permutation (problem 31)
            int i = n - 2;
            while (p[i] >= p[i + 1]) {
                i--;
            }
            int j = n - 1;
            while (p[j] <= p[i]) {
                j--;
            }
            char tmp = p[i];
            p[i] = p[j];
            p[j] = tmp;
            for (int lo = i + 1, hi = n - 1; lo < hi; lo++, hi--) {
                tmp = p[lo];
                p[lo] = p[hi];
                p[hi] = tmp;
            }
        }
        return new String(p);
    }
}
