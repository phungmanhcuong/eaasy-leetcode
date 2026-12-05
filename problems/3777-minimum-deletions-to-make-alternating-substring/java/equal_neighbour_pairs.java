class Solution {
    private int[] tree;
    private int n;

    public int[] minDeletions(String s, int[][] queries) {
        char[] c = s.toCharArray();
        n = c.length;
        tree = new int[n + 1];
        for (int i = 0; i + 1 < n; i++) {
            if (c[i] == c[i + 1]) {
                add(i, 1); // mark pair (i, i + 1)
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int j = q[1];
                for (int i = Math.max(0, j - 1); i <= Math.min(j, n - 2); i++) {
                    if (c[i] == c[i + 1]) {
                        add(i, -1); // the pairs around j change
                    }
                }
                c[j] = c[j] == 'A' ? 'B' : 'A';
                for (int i = Math.max(0, j - 1); i <= Math.min(j, n - 2); i++) {
                    if (c[i] == c[i + 1]) {
                        add(i, 1);
                    }
                }
            } else {
                int l = q[1];
                int r = q[2];
                res.add(r > l ? prefix(r - 1) - prefix(l - 1) : 0); // pairs (l, l+1) .. (r-1, r)
            }
        }
        int[] out = new int[res.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = res.get(i);
        }
        return out;
    }

    private void add(int i, int d) {
        for (i++; i <= n; i += i & -i) {
            tree[i] += d;
        }
    }

    private int prefix(int i) { // marks at pairs 0 .. i
        int s = 0;
        for (i++; i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }
}
