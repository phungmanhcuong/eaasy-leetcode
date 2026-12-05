class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> unused = new HashSet<>(wordList);
        if (!unused.contains(endWord)) {
            return 0;
        }
        Set<String> front = new HashSet<>(List.of(beginWord));
        Set<String> back = new HashSet<>(List.of(endWord));
        unused.remove(beginWord);
        unused.remove(endWord);
        int length = 2; // words on a path that joins the two frontiers directly
        while (!front.isEmpty()) {
            if (front.size() > back.size()) { // always expand the smaller side
                Set<String> tmp = front;
                front = back;
                back = tmp;
            }
            Set<String> next = new HashSet<>();
            for (String word : front) {
                char[] letters = word.toCharArray();
                for (int i = 0; i < letters.length; i++) {
                    char original = letters[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        letters[i] = c;
                        String cand = new String(letters);
                        if (back.contains(cand)) {
                            return length; // the two searches meet
                        }
                        if (unused.remove(cand)) {
                            next.add(cand);
                        }
                    }
                    letters[i] = original;
                }
            }
            front = next;
            length++;
        }
        return 0;
    }
}
