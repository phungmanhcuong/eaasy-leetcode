class Solution {
    public int longestBalanced(String s) {
        int n = s.length();
        int best = 0;
        int run = 0; // one letter: the longest run
        for (int i = 0; i < n; i++) {
            run = i > 0 && s.charAt(i) == s.charAt(i - 1) ? run + 1 : 1;
            best = Math.max(best, run);
        }
        char[][] pairs = {{'a', 'b', 'c'}, {'a', 'c', 'b'}, {'b', 'c', 'a'}}; // two letters, the third excluded
        for (char[] p : pairs) {
            Map<Integer, Integer> first = new HashMap<>(); // difference -> first index with it
            int diff = 0;
            first.put(0, -1);
            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if (c == p[2]) { // the third letter cuts the stretch
                    first.clear();
                    diff = 0;
                    first.put(0, i);
                    continue;
                }
                diff += c == p[0] ? 1 : -1;
                Integer at = first.putIfAbsent(diff, i);
                if (at != null) {
                    best = Math.max(best, i - at); // equal counts since that index
                }
            }
        }
        Map<Long, Integer> first = new HashMap<>(); // all three letters: two differences
        int a = 0;
        int b = 0;
        int c = 0;
        first.put(0L, -1);
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == 'a') {
                a++;
            } else if (ch == 'b') {
                b++;
            } else {
                c++;
            }
            long key = (long) (a - b) * 400_000L + (b - c);
            Integer at = first.putIfAbsent(key, i);
            if (at != null) {
                best = Math.max(best, i - at);
            }
        }
        return best;
    }
}
