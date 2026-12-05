class Solution {
    private char[] cur;
    private String target;
    private int best;

    public int kSimilarity(String s1, String s2) {
        cur = s1.toCharArray();
        target = s2;
        best = s1.length(); // n - 1 swaps always suffice
        search(0, 0);
        return best;
    }

    private void search(int i, int swaps) {
        while (i < cur.length && cur[i] == target.charAt(i)) {
            i++;
        }
        if (i == cur.length) {
            best = Math.min(best, swaps);
            return;
        }
        if (swaps + 1 >= best) {
            return; // at least one more swap is needed: no improvement possible
        }
        for (int j = i + 1; j < cur.length; j++) {
            if (cur[j] == target.charAt(i) && cur[j] != target.charAt(j)) {
                boolean perfect = cur[i] == target.charAt(j); // this swap fixes both positions
                swap(i, j);
                search(i + 1, swaps + 1);
                swap(i, j);
                if (perfect) {
                    break; // a swap that fixes two positions is never worse than any other choice
                }
            }
        }
    }

    private void swap(int i, int j) {
        char t = cur[i];
        cur[i] = cur[j];
        cur[j] = t;
    }
}
