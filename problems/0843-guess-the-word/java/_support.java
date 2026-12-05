/** LeetCode's hidden interface: tells how many positions of a guess match the secret word. */
class Master {
    private final String secret;
    private final Set<String> words;
    int calls = 0;
    int callsWhenFound = -1;

    Master(String secret, String[] words) {
        this.secret = secret;
        this.words = new HashSet<>(Arrays.asList(words));
    }

    public int guess(String word) {
        calls++;
        if (!words.contains(word)) {
            return -1;
        }
        int matches = 0;
        for (int i = 0; i < secret.length(); i++) {
            if (secret.charAt(i) == word.charAt(i)) {
                matches++;
            }
        }
        if (matches == secret.length() && callsWhenFound < 0) {
            callsWhenFound = calls;
        }
        return matches;
    }
}
