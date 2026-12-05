class WordDictionary {
    private final Map<Integer, Set<String>> byLength = new HashMap<>();

    public WordDictionary() {
    }

    public void addWord(String word) {
        byLength.computeIfAbsent(word.length(), k -> new HashSet<>()).add(word);
    }

    public boolean search(String word) {
        Set<String> candidates = byLength.get(word.length());
        if (candidates == null) {
            return false;
        }
        if (word.indexOf('.') < 0) {
            return candidates.contains(word); // no wildcard: a plain lookup
        }
        for (String cand : candidates) {
            int i = 0;
            while (i < word.length() && (word.charAt(i) == '.' || word.charAt(i) == cand.charAt(i))) {
                i++;
            }
            if (i == word.length()) {
                return true;
            }
        }
        return false;
    }
}
