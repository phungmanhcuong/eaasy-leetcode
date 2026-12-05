class Solution {
    public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
        int n = s.length();
        int ones = 0;
        List<int[]> blocks = new ArrayList<>(); // 0 blocks: {start, end}
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            if (s.charAt(i) == '0') {
                blocks.add(new int[] {i, j - 1});
            } else {
                ones += j - i;
            }
            i = j;
        }
        int m = blocks.size();
        int[] pair = new int[Math.max(0, m - 1)]; // pair[t]: size of block t + size of block t + 1
        for (int t = 0; t + 1 < m; t++) {
            pair[t] = size(blocks.get(t)) + size(blocks.get(t + 1));
        }
        int[][] table = sparse(pair);
        List<Integer> res = new ArrayList<>();
        for (int[] q : queries) {
            int l = q[0];
            int r = q[1];
            int a = firstEndingAtOrAfter(blocks, l); // first 0 block that reaches into the range
            int b = lastStartingAtOrBefore(blocks, r); // last one
            int gain = 0;
            if (a != -1 && b != -1 && b > a) {
                int clipA = blocks.get(a)[1] - Math.max(blocks.get(a)[0], l) + 1; // cut at the left end
                int clipB = Math.min(blocks.get(b)[1], r) - blocks.get(b)[0] + 1; // cut at the right end
                if (b == a + 1) {
                    gain = clipA + clipB;
                } else {
                    gain = Math.max(clipA + size(blocks.get(a + 1)), size(blocks.get(b - 1)) + clipB);
                    if (a + 1 <= b - 2) { // whole pairs strictly inside
                        gain = Math.max(gain, query(table, a + 1, b - 2));
                    }
                }
            }
            res.add(ones + gain);
        }
        return res;
    }

    private int size(int[] block) {
        return block[1] - block[0] + 1;
    }

    private int firstEndingAtOrAfter(List<int[]> blocks, int l) {
        int lo = 0;
        int hi = blocks.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (blocks.get(mid)[1] < l) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo == blocks.size() ? -1 : lo;
    }

    private int lastStartingAtOrBefore(List<int[]> blocks, int r) {
        int lo = 0;
        int hi = blocks.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (blocks.get(mid)[0] <= r) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo - 1;
    }

    private int[][] sparse(int[] a) {
        int n = a.length;
        int levels = 1;
        while ((1 << levels) <= Math.max(1, n)) {
            levels++;
        }
        int[][] t = new int[levels][];
        t[0] = a.clone();
        for (int l = 1; l < levels; l++) {
            int len = n - (1 << l) + 1;
            t[l] = new int[Math.max(0, len)];
            for (int i = 0; i < len; i++) {
                t[l][i] = Math.max(t[l - 1][i], t[l - 1][i + (1 << (l - 1))]);
            }
        }
        return t;
    }

    private int query(int[][] t, int lo, int hi) {
        int l = 31 - Integer.numberOfLeadingZeros(hi - lo + 1);
        return Math.max(t[l][lo], t[l][hi - (1 << l) + 1]);
    }
}
