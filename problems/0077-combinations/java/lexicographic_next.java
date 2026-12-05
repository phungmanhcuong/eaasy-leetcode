class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        int[] c = new int[k];
        for (int i = 0; i < k; i++) {
            c[i] = i + 1; // the first combination: 1, 2, ..., k
        }
        while (true) {
            List<Integer> copy = new ArrayList<>();
            for (int v : c) {
                copy.add(v);
            }
            res.add(copy);
            // the rightmost position that can still grow: position i may hold at most n - k + 1 + i
            int i = k - 1;
            while (i >= 0 && c[i] == n - k + 1 + i) {
                i--;
            }
            if (i < 0) {
                return res; // that was the last combination
            }
            c[i]++;
            for (int j = i + 1; j < k; j++) {
                c[j] = c[j - 1] + 1; // everything after it restarts as small as possible
            }
        }
    }
}
