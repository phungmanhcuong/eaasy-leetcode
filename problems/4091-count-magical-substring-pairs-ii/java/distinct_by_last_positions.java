class Solution {
    public long countMagicalPairs(String s) {
        int n = s.length();
        long[][] left = new long[n][]; // left[j][d] = substrings ending at j with d different letters
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for (int j = 0; j < n; j++) {
            last[s.charAt(j) - 'a'] = j;
            left[j] = countByGaps(last, -1, true);
        }
        int[] next = new int[26];
        Arrays.fill(next, n);
        long total = 0;
        for (int j = n - 1; j >= 1; j--) { // the right piece starts at j
            next[s.charAt(j) - 'a'] = j;
            long[] right = countByGaps(next, n, false);
            long[] l = left[j - 1];
            for (int d = 1; d <= 26; d++) {
                total += l[d] * right[d];
            }
        }
        return total;
    }

    /** From the nearest positions of each letter (none = `none`), count substrings by their number of different letters. */
    private long[] countByGaps(int[] where, int none, boolean goingLeft) {
        List<Integer> p = new ArrayList<>();
        for (int x : where) {
            if (x != none) {
                p.add(x);
            }
        }
        // nearest first: from the end going left (largest first), or from the start going right (smallest first)
        p.sort(goingLeft ? Collections.reverseOrder() : Comparator.naturalOrder());
        long[] count = new long[27];
        for (int d = 1; d <= p.size(); d++) {
            int here = p.get(d - 1);
            int beyond = d < p.size() ? p.get(d) : none; // the next letter to join
            count[d] = Math.abs(here - beyond); // the far end can be anywhere in between
        }
        return count;
    }
}
