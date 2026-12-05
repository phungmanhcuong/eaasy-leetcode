class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        int[] prev = new int[n]; // previous index with the same letter, or -1
        int[] next = new int[n]; // next index with the same letter, or n
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            prev[i] = last[s.charAt(i) - 'A'];
            last[s.charAt(i) - 'A'] = i;
        }
        Arrays.fill(last, n);
        for (int i = n - 1; i >= 0; i--) {
            next[i] = last[s.charAt(i) - 'A'];
            last[s.charAt(i) - 'A'] = i;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            // substrings in which s[i] is the only copy of its letter: start in (prev, i], end in [i, next)
            total += (long) (i - prev[i]) * (next[i] - i);
        }
        return (int) total;
    }
}
