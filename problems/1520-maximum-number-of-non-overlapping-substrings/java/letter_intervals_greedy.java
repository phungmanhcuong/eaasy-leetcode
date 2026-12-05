class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, n);
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            first[c] = Math.min(first[c], i);
            last[c] = i;
        }
        List<int[]> pieces = new ArrayList<>(); // {start, end} of each valid piece
        for (int c = 0; c < 26; c++) {
            if (first[c] == n) {
                continue;
            }
            int start = first[c];
            int end = last[c];
            boolean valid = true;
            for (int i = start; i <= end && valid; i++) { // grow until every letter inside is complete
                int d = s.charAt(i) - 'a';
                if (first[d] < start) {
                    valid = false; // it would have to reach further left: a piece starting at another letter covers it
                } else {
                    end = Math.max(end, last[d]);
                }
            }
            if (valid) {
                pieces.add(new int[] {start, end});
            }
        }
        pieces.sort((a, b) -> a[1] - b[1]); // earliest end first
        List<String> res = new ArrayList<>();
        int lastEnd = -1;
        for (int[] p : pieces) {
            if (p[0] > lastEnd) { // does not overlap the pieces already taken
                res.add(s.substring(p[0], p[1] + 1));
                lastEnd = p[1];
            }
        }
        return res;
    }
}
