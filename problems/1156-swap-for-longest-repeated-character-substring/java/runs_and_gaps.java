class Solution {
    public int maxRepOpt1(String text) {
        int n = text.length();
        int[] total = new int[26];
        for (char c : text.toCharArray()) {
            total[c - 'a']++;
        }
        List<int[]> runs = new ArrayList<>(); // {letter, start, length}
        for (int i = 0; i < n; ) {
            int j = i;
            while (j < n && text.charAt(j) == text.charAt(i)) {
                j++;
            }
            runs.add(new int[] {text.charAt(i) - 'a', i, j - i});
            i = j;
        }
        int best = 0;
        for (int r = 0; r < runs.size(); r++) {
            int[] run = runs.get(r);
            // lengthen the run by swapping in one more copy, if the letter has one elsewhere
            best = Math.max(best, Math.min(run[2] + 1, total[run[0]]));
            if (r + 2 < runs.size()) {
                int[] gap = runs.get(r + 1);
                int[] after = runs.get(r + 2);
                if (gap[2] == 1 && after[0] == run[0]) {
                    // bridge the single character between two runs of the same letter;
                    // if no third copy exists, the bridge is taken from the end of one of the runs
                    best = Math.max(best, Math.min(run[2] + after[2] + 1, total[run[0]]));
                }
            }
        }
        return best;
    }
}
