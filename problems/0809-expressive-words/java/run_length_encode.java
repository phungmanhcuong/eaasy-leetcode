class Solution {
    public int expressiveWords(String s, String[] words) {
        List<int[]> target = encode(s);
        int count = 0;
        for (String w : words) {
            List<int[]> runs = encode(w);
            if (runs.size() != target.size()) {
                continue;
            }
            boolean ok = true;
            for (int k = 0; k < runs.size() && ok; k++) {
                int[] a = target.get(k);
                int[] b = runs.get(k);
                ok = a[0] == b[0] && (a[1] == b[1] || (a[1] > b[1] && a[1] >= 3));
            }
            if (ok) {
                count++;
            }
        }
        return count;
    }

    /** Run-length encoding as {letter, length} pairs. */
    private List<int[]> encode(String t) {
        List<int[]> runs = new ArrayList<>();
        for (int i = 0; i < t.length(); i++) {
            if (i > 0 && t.charAt(i) == t.charAt(i - 1)) {
                runs.get(runs.size() - 1)[1]++;
            } else {
                runs.add(new int[] {t.charAt(i), 1});
            }
        }
        return runs;
    }
}
