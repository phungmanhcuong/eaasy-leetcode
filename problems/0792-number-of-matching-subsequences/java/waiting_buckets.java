class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        // waiting[c]: entries {word index, position} of the words whose next needed letter is c
        List<List<int[]>> waiting = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            waiting.add(new ArrayList<>());
        }
        for (int w = 0; w < words.length; w++) {
            waiting.get(words[w].charAt(0) - 'a').add(new int[] {w, 0});
        }
        int matched = 0;
        for (char c : s.toCharArray()) {
            List<int[]> bucket = waiting.get(c - 'a');
            waiting.set(c - 'a', new ArrayList<>()); // a word may wait for the same letter again
            for (int[] entry : bucket) {
                String word = words[entry[0]];
                int next = entry[1] + 1;
                if (next == word.length()) {
                    matched++; // every letter of the word has been found in order
                } else {
                    waiting.get(word.charAt(next) - 'a').add(new int[] {entry[0], next});
                }
            }
        }
        return matched;
    }
}
