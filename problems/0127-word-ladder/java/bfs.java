class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> unused = new HashSet<>(wordList); // words not reached yet
        if (!unused.contains(endWord)) {
            return 0;
        }
        Deque<String> queue = new ArrayDeque<>();
        queue.add(beginWord);
        unused.remove(beginWord);
        int length = 1; // number of words in the sequence so far
        while (!queue.isEmpty()) {
            for (int k = queue.size(); k > 0; k--) {
                String word = queue.poll();
                if (word.equals(endWord)) {
                    return length;
                }
                char[] letters = word.toCharArray();
                for (int i = 0; i < letters.length; i++) {
                    char original = letters[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        letters[i] = c;
                        String next = new String(letters);
                        if (unused.remove(next)) { // in the list and not reached before
                            queue.add(next);
                        }
                    }
                    letters[i] = original;
                }
            }
            length++;
        }
        return 0;
    }
}
