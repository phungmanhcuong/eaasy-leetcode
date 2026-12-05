class Solution {
    public int minValidStrings(String[] words, String target) {
        List<int[]> trie = new ArrayList<>(); // trie[node][letter] = child (0 = none)
        trie.add(new int[26]);
        for (String w : words) {
            int node = 0;
            for (char c : w.toCharArray()) {
                if (trie.get(node)[c - 'a'] == 0) {
                    trie.get(node)[c - 'a'] = trie.size();
                    trie.add(new int[26]);
                }
                node = trie.get(node)[c - 'a'];
            }
        }
        int n = target.length();
        int[] best = new int[n + 1]; // best[i]: fewest pieces for target[0..i-1]
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int i = 0; i < n; i++) {
            if (best[i] == Integer.MAX_VALUE) {
                continue;
            }
            int node = 0;
            for (int j = i; j < n; j++) { // every prefix of a word is a valid piece
                node = trie.get(node)[target.charAt(j) - 'a'];
                if (node == 0) {
                    break;
                }
                best[j + 1] = Math.min(best[j + 1], best[i] + 1);
            }
        }
        return best[n] == Integer.MAX_VALUE ? -1 : best[n];
    }
}
