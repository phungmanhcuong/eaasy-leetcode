class Solution {
    public int[] movesToStamp(String stamp, String target) {
        char[] s = target.toCharArray();
        int n = s.length;
        int m = stamp.length();
        List<Integer> order = new ArrayList<>(); // positions in the order they are erased
        int erased = 0;
        boolean[] done = new boolean[n - m + 1]; // windows already erased
        boolean progress = true;
        while (erased < n && progress) {
            progress = false;
            for (int i = 0; i + m <= n; i++) {
                if (done[i]) {
                    continue;
                }
                int fresh = 0; // letters in the window that are not yet wildcards
                boolean match = true;
                for (int k = 0; k < m && match; k++) {
                    if (s[i + k] == '?') {
                        continue; // a later stamp covers this cell: anything fits
                    }
                    match = s[i + k] == stamp.charAt(k);
                    fresh++;
                }
                if (match && fresh > 0) {
                    for (int k = 0; k < m; k++) {
                        if (s[i + k] != '?') {
                            s[i + k] = '?';
                            erased++;
                        }
                    }
                    done[i] = true;
                    order.add(i);
                    progress = true;
                }
            }
        }
        if (erased < n) {
            return new int[0];
        }
        int[] res = new int[order.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = order.get(res.length - 1 - i); // the last window erased was the first stamp applied
        }
        return res;
    }
}
