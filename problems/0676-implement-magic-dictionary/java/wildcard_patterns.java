class MagicDictionary {
    private final Set<String> words = new HashSet<>();
    private final Map<String, Integer> patterns = new HashMap<>(); // "h*llo" -> number of words matching it

    public MagicDictionary() {
    }

    public void buildDict(String[] dictionary) {
        for (String word : dictionary) {
            words.add(word);
            char[] chars = word.toCharArray();
            for (int i = 0; i < chars.length; i++) {
                char saved = chars[i];
                chars[i] = '*';
                patterns.merge(new String(chars), 1, Integer::sum);
                chars[i] = saved;
            }
        }
    }

    public boolean search(String searchWord) {
        boolean known = words.contains(searchWord);
        char[] chars = searchWord.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char saved = chars[i];
            chars[i] = '*';
            int matches = patterns.getOrDefault(new String(chars), 0);
            chars[i] = saved;
            // a match that is the word itself does not count: some other word must share the pattern
            if (matches > 1 || (matches == 1 && !known)) {
                return true;
            }
        }
        return false;
    }
}
