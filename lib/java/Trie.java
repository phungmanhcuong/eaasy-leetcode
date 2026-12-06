/** Insert lowercase words and ask whether a word or a prefix is present, in O(word length). */
final class Trie {
    private final Trie[] next = new Trie[26];
    private boolean end;

    void insert(String word) {
        Trie node = this;
        for (char ch : word.toCharArray()) {
            int c = ch - 'a';
            if (node.next[c] == null) {
                node.next[c] = new Trie();
            }
            node = node.next[c];
        }
        node.end = true;
    }

    private Trie walk(String s) {
        Trie node = this;
        for (char ch : s.toCharArray()) {
            node = node.next[ch - 'a'];
            if (node == null) {
                return null;
            }
        }
        return node;
    }

    boolean contains(String word) {
        Trie node = walk(word);
        return node != null && node.end;
    }

    boolean hasPrefix(String prefix) {
        return walk(prefix) != null;
    }
}
