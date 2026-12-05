class Solution {
    public int shortestMatchingSubstring(String s, String p) {
        int first = p.indexOf('*');
        int second = p.indexOf('*', first + 1);
        String a = p.substring(0, first);
        String b = p.substring(first + 1, second);
        String c = p.substring(second + 1);
        int[] at = starts(s, a);
        int[] bt = starts(s, b);
        int[] ct = starts(s, c);
        int best = Integer.MAX_VALUE;
        for (int j : bt) {
            int i = lastAtMost(at, j - a.length()); // A must end before B starts
            int k = firstAtLeast(ct, j + b.length()); // C must start after B ends
            if (i >= 0 && k >= 0) {
                best = Math.min(best, k + c.length() - i);
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    /** Every start index where part occurs in s (every index for an empty part), in order, via KMP. */
    private int[] starts(String s, String part) {
        int n = s.length();
        int m = part.length();
        List<Integer> res = new ArrayList<>();
        if (m == 0) {
            for (int i = 0; i <= n; i++) {
                res.add(i);
            }
        } else {
            int[] fail = new int[m]; // longest proper border of part[0..i]
            for (int i = 1, k = 0; i < m; i++) {
                while (k > 0 && part.charAt(i) != part.charAt(k)) {
                    k = fail[k - 1];
                }
                if (part.charAt(i) == part.charAt(k)) {
                    k++;
                }
                fail[i] = k;
            }
            for (int i = 0, k = 0; i < n; i++) {
                while (k > 0 && s.charAt(i) != part.charAt(k)) {
                    k = fail[k - 1];
                }
                if (s.charAt(i) == part.charAt(k)) {
                    k++;
                }
                if (k == m) {
                    res.add(i - m + 1);
                    k = fail[k - 1];
                }
            }
        }
        int[] out = new int[res.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = res.get(i);
        }
        return out;
    }

    private int lastAtMost(int[] a, int x) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] <= x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo == 0 ? -1 : a[lo - 1];
    }

    private int firstAtLeast(int[] a, int x) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] < x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo == a.length ? -1 : a[lo];
    }
}
