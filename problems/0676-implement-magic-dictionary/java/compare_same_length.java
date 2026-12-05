class MagicDictionary {
    private final Map<Integer, List<String>> byLength = new HashMap<>();

    public MagicDictionary() {
    }

    public void buildDict(String[] dictionary) {
        for (String word : dictionary) {
            byLength.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        }
    }

    public boolean search(String searchWord) {
        for (String word : byLength.getOrDefault(searchWord.length(), Collections.emptyList())) {
            int diff = 0;
            for (int i = 0; i < word.length() && diff < 2; i++) {
                if (word.charAt(i) != searchWord.charAt(i)) {
                    diff++;
                }
            }
            if (diff == 1) {
                return true; // exactly one letter differs
            }
        }
        return false;
    }
}
