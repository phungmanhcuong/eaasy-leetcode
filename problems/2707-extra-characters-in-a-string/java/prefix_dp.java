class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        int n = s.length();
        Set<String> words = new HashSet<>(Arrays.asList(dictionary));
        int[] best = new int[n + 1]; // best[i]: fewest extra letters in s[0..i-1]
        for (int i = 1; i <= n; i++) {
            best[i] = best[i - 1] + 1; // letter i - 1 is left over
            for (int j = 0; j < i; j++) {
                if (words.contains(s.substring(j, i))) {
                    best[i] = Math.min(best[i], best[j]); // the prefix ends with a whole word
                }
            }
        }
        return best[n];
    }
}
