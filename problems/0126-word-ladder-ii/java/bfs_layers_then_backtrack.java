class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> res = new ArrayList<>();
        Set<String> unused = new HashSet<>(wordList);
        if (!unused.contains(endWord)) {
            return res;
        }
        unused.remove(beginWord);
        Map<String, List<String>> parents = new HashMap<>(); // word -> the words one layer earlier that lead to it
        Set<String> layer = new HashSet<>(List.of(beginWord));
        boolean found = false;
        while (!layer.isEmpty() && !found) {
            Set<String> next = new HashSet<>();
            for (String word : layer) {
                char[] letters = word.toCharArray();
                for (int i = 0; i < letters.length; i++) {
                    char original = letters[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        letters[i] = c;
                        String cand = new String(letters);
                        if (unused.contains(cand)) { // not reached in an EARLIER layer
                            next.add(cand);
                            parents.computeIfAbsent(cand, k -> new ArrayList<>()).add(word);
                            if (cand.equals(endWord)) {
                                found = true;
                            }
                        }
                    }
                    letters[i] = original;
                }
            }
            unused.removeAll(next); // only now: several words of this layer may share a successor
            layer = next;
        }
        if (found) {
            LinkedList<String> path = new LinkedList<>();
            path.add(endWord);
            collect(endWord, beginWord, parents, path, res);
        }
        return res;
    }

    /** Walks from the end word back to the begin word along recorded predecessors. */
    private void collect(String word, String beginWord, Map<String, List<String>> parents,
            LinkedList<String> path, List<List<String>> res) {
        if (word.equals(beginWord)) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (String parent : parents.getOrDefault(word, List.of())) {
            path.addFirst(parent);
            collect(parent, beginWord, parents, path, res);
            path.removeFirst();
        }
    }
}
