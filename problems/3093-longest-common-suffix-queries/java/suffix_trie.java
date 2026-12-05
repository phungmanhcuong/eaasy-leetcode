class Solution {
    public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
        List<int[]> next = new ArrayList<>(); // trie children per node
        List<Integer> best = new ArrayList<>(); // best container word through each node
        next.add(new int[26]);
        best.add(-1);
        for (int w = 0; w < wordsContainer.length; w++) {
            String s = wordsContainer[w];
            int node = 0;
            best.set(0, better(wordsContainer, best.get(0), w));
            for (int i = s.length() - 1; i >= 0; i--) { // backwards: suffixes become prefixes
                int c = s.charAt(i) - 'a';
                if (next.get(node)[c] == 0) {
                    next.get(node)[c] = next.size();
                    next.add(new int[26]);
                    best.add(-1);
                }
                node = next.get(node)[c];
                best.set(node, better(wordsContainer, best.get(node), w));
            }
        }
        int[] res = new int[wordsQuery.length];
        for (int q = 0; q < wordsQuery.length; q++) {
            String s = wordsQuery[q];
            int node = 0;
            for (int i = s.length() - 1; i >= 0 && next.get(node)[s.charAt(i) - 'a'] != 0; i--) {
                node = next.get(node)[s.charAt(i) - 'a']; // longest shared suffix so far
            }
            res[q] = best.get(node);
        }
        return res;
    }

    /** Shorter word wins; on equal length, the earlier one (a) stays. */
    private int better(String[] words, int a, int b) {
        if (a == -1 || words[b].length() < words[a].length()) {
            return b;
        }
        return a;
    }
}
