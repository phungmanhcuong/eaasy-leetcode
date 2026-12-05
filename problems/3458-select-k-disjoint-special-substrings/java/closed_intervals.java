class Solution {
    public boolean maxSubstringLength(String s, int k) {
        if (k == 0) {
            return true;
        }
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (first[c] == -1) {
                first[c] = i;
            }
            last[c] = i;
        }
        List<int[]> spans = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            if (first[c] == -1) {
                continue;
            }
            int start = first[c];
            int end = last[c];
            boolean ok = true;
            for (int i = start; i <= end && ok; i++) {
                int d = s.charAt(i) - 'a';
                if (first[d] < start) {
                    ok = false; // a letter inside also appears before the start
                }
                end = Math.max(end, last[d]); // stretch to cover all its copies
            }
            if (ok && !(start == 0 && end == n - 1)) { // not the whole string
                spans.add(new int[] {start, end});
            }
        }
        spans.sort((a, b) -> Integer.compare(a[1], b[1])); // earliest end first
        int count = 0;
        int lastEnd = -1;
        for (int[] sp : spans) {
            if (sp[0] > lastEnd) {
                count++;
                lastEnd = sp[1];
            }
        }
        return count >= k;
    }
}
