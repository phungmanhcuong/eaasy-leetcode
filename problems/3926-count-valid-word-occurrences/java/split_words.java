class Solution {
    public int[] countWordOccurrences(String[] chunks, String[] queries) {
        String s = String.join("", chunks);
        int n = s.length();
        Map<String, Integer> count = new HashMap<>();
        int start = -1; // start of the current word, or -1
        for (int i = 0; i <= n; i++) {
            boolean part = false;
            if (i < n) {
                char c = s.charAt(i);
                if (Character.isLetter(c)) {
                    part = true;
                } else if (c == '-' && i > 0 && i + 1 < n
                        && Character.isLetter(s.charAt(i - 1)) && Character.isLetter(s.charAt(i + 1))) {
                    part = true; // a joiner hyphen
                }
            }
            if (part && start < 0) {
                start = i;
            } else if (!part && start >= 0) {
                count.merge(s.substring(start, i), 1, Integer::sum); // a word just ended
                start = -1;
            }
        }
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            ans[i] = count.getOrDefault(queries[i], 0);
        }
        return ans;
    }
}
