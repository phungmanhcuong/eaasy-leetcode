class Solution {
    public int[] lexSmallestNegatedPerm(int n, long target) {
        long total = (long) n * (n + 1) / 2;
        long diff = total - target;
        if (diff < 0 || diff % 2 != 0 || diff / 2 > total) {
            return new int[0]; // no set of negated numbers gives this sum
        }
        long need = diff / 2; // the negated numbers must add up to this
        boolean[] negated = new boolean[n + 1];
        for (int x = n; x >= 1 && need > 0; x--) {
            if (x <= need) { // take the biggest numbers that still fit
                negated[x] = true;
                need -= x;
            }
        }
        int[] res = new int[n];
        int k = 0;
        for (int x = n; x >= 1; x--) {
            if (negated[x]) {
                res[k++] = -x; // most negative first
            }
        }
        for (int x = 1; x <= n; x++) {
            if (!negated[x]) {
                res[k++] = x; // then the rest, smallest first
            }
        }
        return res;
    }
}
